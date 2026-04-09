package ParcelBackend.business;

import ParcelBackend.helper.ParcelInfo;
import ParcelBackend.helper.ParcelsXML;
import ParcelBackend.persistence.Parcel_CRUD;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ParcelBusiness {

    public ParcelsXML getParcelsForTenant(String tenantUserId) {
        List<ParcelInfo> list = Parcel_CRUD.readByTenant(tenantUserId);

        ParcelsXML parcelsXML = new ParcelsXML();
        parcelsXML.setParcels(new ArrayList<>(list));

        // Publish async message to parcel_channel
        try {
            String message = "PARCEL_CHECKED:" + tenantUserId;
            Messaging.sendmessage(message);
        } catch (IOException e) {
            System.out.println("Messaging error: " + e.getMessage());
        }

        return parcelsXML;
    }
}