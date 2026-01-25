/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import utils.DBUtils;

/**
 *
 * @author Lenovo
 */
public class WishlistDAO {
    public void toggleWishlist(String userID, String eventID) {
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;
        try {
            conn = DBUtils.getConnection();
            
            // Check xem đã tồn tại chưa
            String checkSql = "SELECT userID FROM tblWishlist WHERE userID=? AND eventID=?";
            ptm = conn.prepareStatement(checkSql);
            ptm.setString(1, userID);
            ptm.setString(2, eventID);
            rs = ptm.executeQuery();
            
            if (rs.next()) {
                // Đã có -> Xóa (Unlike)
                String deleteSql = "DELETE FROM tblWishlist WHERE userID=? AND eventID=?";
                ptm = conn.prepareStatement(deleteSql);
                ptm.setString(1, userID);
                ptm.setString(2, eventID);
                ptm.executeUpdate();
            } else {
                // Chưa có -> Thêm (Like)
                String insertSql = "INSERT INTO tblWishlist(userID, eventID) VALUES(?,?)";
                ptm = conn.prepareStatement(insertSql);
                ptm.setString(1, userID);
                ptm.setString(2, eventID);
                ptm.executeUpdate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Bro nhớ close resource nhé (tôi viết gọn)
            try { if(conn!=null) conn.close(); } catch(Exception e){}
        }
    }

    // 2. Lấy danh sách yêu thích của User (JOIN bảng Event)
    public List<EventDTO> getWishlistByUser(String userID) {
        List<EventDTO> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;
        try {
            conn = DBUtils.getConnection();
            // Join tblWishlist với tblEvents để lấy thông tin chi tiết sự kiện
            String sql = "SELECT E.* FROM tblWishlist W JOIN tblEvents E ON W.eventID = E.id WHERE W.userID = ?";
            ptm = conn.prepareStatement(sql);
            ptm.setString(1, userID);
            rs = ptm.executeQuery();
            
            while (rs.next()) {
                list.add(new EventDTO(
                    rs.getString("id"),
                    rs.getString("name"),
                    rs.getString("location"),
                    rs.getDate("date"),
                    rs.getDouble("price"),
                    rs.getInt("availableSeats")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
