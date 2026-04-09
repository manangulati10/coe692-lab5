package ParcelBackend.persistence;

import ParcelBackend.helper.ParcelInfo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Parcel_CRUD {

    public static List<ParcelInfo> readByTenant(String tenantUserId) {
        List<ParcelInfo> list = new ArrayList<>();

        try (Connection con = DBConnection.getCon()) {

            String q = "SELECT * FROM Parcel WHERE tenantUserId = ?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, tenantUserId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                ParcelInfo p = new ParcelInfo();
                p.setParcelId(rs.getInt("parcelId"));
                p.setCompanyName(rs.getString("companyName"));
                p.setDateReceived(rs.getString("dateReceived"));
                p.setTimeReceived(rs.getString("timeReceived"));
                p.setTenantUserId(rs.getString("tenantUserId"));
                list.add(p);
            }

        } catch (Exception e) {
            System.out.println("Parcel_CRUD.readByTenant error: " + e);
        }

        return list;
    }
}