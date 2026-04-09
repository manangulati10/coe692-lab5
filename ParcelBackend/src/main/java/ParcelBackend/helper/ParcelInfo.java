package ParcelBackend.helper;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "parcel")
@XmlAccessorType(XmlAccessType.FIELD)
public class ParcelInfo {

    private int parcelId;
    private String companyName;
    private String dateReceived;
    private String timeReceived;
    private String tenantUserId;

    public ParcelInfo() {}

    public int getParcelId() { return parcelId; }
    public void setParcelId(int parcelId) { this.parcelId = parcelId; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getDateReceived() { return dateReceived; }
    public void setDateReceived(String dateReceived) { this.dateReceived = dateReceived; }

    public String getTimeReceived() { return timeReceived; }
    public void setTimeReceived(String timeReceived) { this.timeReceived = timeReceived; }

    public String getTenantUserId() { return tenantUserId; }
    public void setTenantUserId(String tenantUserId) { this.tenantUserId = tenantUserId; }
}