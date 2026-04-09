package ParcelBackend.helper;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "parcels")
@XmlAccessorType(XmlAccessType.FIELD)
public class ParcelsXML {

    @XmlElement(name = "parcel")
    private ArrayList<ParcelInfo> parcels;

    public ParcelsXML() {}

    public List<ParcelInfo> getParcels() {
        return parcels;
    }

    public void setParcels(ArrayList<ParcelInfo> parcels) {
        this.parcels = parcels;
    }
}