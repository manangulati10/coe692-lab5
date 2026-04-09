package Frontend.business;

import io.kubemq.sdk.basic.ServerAddressNotSuppliedException;
import io.kubemq.sdk.event.EventReceive;
import io.kubemq.sdk.subscription.EventsStoreType;
import io.kubemq.sdk.subscription.SubscribeRequest;
import io.kubemq.sdk.subscription.SubscribeType;
import io.kubemq.sdk.tools.Converter;
import io.grpc.stub.StreamObserver;
import javax.net.ssl.SSLException;
import java.io.IOException;

public class Messaging {

    public static void Receiving_Events_Store(String cname)
            throws SSLException, ServerAddressNotSuppliedException {

        String ChannelName = cname;
        String ClientID = "frontend-subscriber";
        String kubeMQAddress = System.getenv("kubeMQAddress");

        io.kubemq.sdk.event.Subscriber subscriber = 
            new io.kubemq.sdk.event.Subscriber(kubeMQAddress);
        SubscribeRequest subscribeRequest = new SubscribeRequest();
        subscribeRequest.setChannel(ChannelName);
        subscribeRequest.setClientID(ClientID);
        subscribeRequest.setSubscribeType(SubscribeType.EventsStore);
        subscribeRequest.setEventsStoreType(EventsStoreType.StartAtSequence);
        subscribeRequest.setEventsStoreTypeValue(1);

        StreamObserver<EventReceive> streamObserver = new StreamObserver<EventReceive>() {
            @Override
            public void onNext(EventReceive value) {
                try {
                    String val = (String) Converter.FromByteArray(value.getBody());
                    System.out.printf("Event Received: EventID: %s, Channel: %s, Body: %s",
                            value.getEventId(), value.getChannel(),
                            Converter.FromByteArray(value.getBody()));

                    String[] msgParts = val.split(":");
                    if (msgParts.length == 2) {
                        if (msgParts[0].equals("PARCEL_CHECKED")) {
                            String tenantUserId = msgParts[1];
                            System.out.println("Parcel checked by tenant: " + tenantUserId);
                        }
                    }
                } catch (IOException e) {
                    System.out.printf("IOException: %s", e.getMessage());
                    e.printStackTrace();
                } catch (ClassNotFoundException e) {
                    System.out.printf("ClassNotFoundException: %s", e.getMessage());
                    e.printStackTrace();
                }
            }

            @Override
            public void onError(Throwable t) {
                System.out.printf("onError: %s", t.getMessage());
            }

            @Override
            public void onCompleted() {
            }
        };

        subscriber.SubscribeToEvents(subscribeRequest, streamObserver);
    }
}