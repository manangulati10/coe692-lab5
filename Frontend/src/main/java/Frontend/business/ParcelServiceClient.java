package Frontend.business;

import java.io.InputStream;
import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.WebTarget;
import javax.ws.rs.core.MediaType;

public class ParcelServiceClient {

    public static String getParcelsXML(String tenantUserId) {
        try {
            Client client = ClientBuilder.newClient();
            String parcelService = System.getenv("parcelService");
            WebTarget target = client.target(
                "http://" + parcelService + "/ParcelBackend/webresources/parcels"
            );

            String xml = target.path(tenantUserId)
                    .request(MediaType.APPLICATION_XML)
                    .get(String.class);

            return xml;

        } catch (Exception e) {
            System.out.println("ParcelServiceClient error: " + e);
            return null;
        }
    }
}