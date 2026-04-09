package ParcelBackend.endpoint;

import ParcelBackend.business.ParcelBusiness;
import ParcelBackend.helper.ParcelsXML;
import java.io.StringWriter;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;

@Path("parcels/{tenantUserId}")
public class ParcelResource {

    public ParcelResource() {}

    @GET
    @Produces(MediaType.APPLICATION_XML + ";charset=utf-8")
    public String getXml(@PathParam("tenantUserId") String tenantUserId) {

        ParcelBusiness business = new ParcelBusiness();
        ParcelsXML parcelsXML = business.getParcelsForTenant(tenantUserId);

        try {
            JAXBContext jaxbContext = JAXBContext.newInstance(ParcelsXML.class);
            Marshaller jaxbMarshaller = jaxbContext.createMarshaller();
            jaxbMarshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

            StringWriter sw = new StringWriter();
            jaxbMarshaller.marshal(parcelsXML, sw);

            return sw.toString();

        } catch (JAXBException ex) {
            Logger.getLogger(ParcelResource.class.getName()).log(Level.SEVERE, null, ex);
            return "error";
        }
    }
}