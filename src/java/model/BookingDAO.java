/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import utils.DBUtils;

/**
 *
 * @author Lenovo
 */
public class BookingDAO {
    // 1. Chức năng Mua vé (Transaction Logic)
    public boolean insertBooking(BookingDTO booking) throws SQLException, ClassNotFoundException {
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;
        boolean check = false;
        
        try {
            conn = DBUtils.getConnection();
            
            // --- BẮT ĐẦU TRANSACTION ---
            conn.setAutoCommit(false); // Tắt chế độ tự lưu để quản lý thủ công
            
            // Bước 1: Check xem còn đủ ghế không?
            String sqlCheck = "SELECT availableSeats FROM tblEvents WHERE id = ?";
            ptm = conn.prepareStatement(sqlCheck);
            ptm.setString(1, booking.getEventID());
            rs = ptm.executeQuery();
            
            int availableSeats = 0;
            if (rs.next()) {
                availableSeats = rs.getInt("availableSeats");
            }
            
            if (availableSeats >= booking.getQuantity()) {
                // Nếu đủ ghế -> Thực hiện trừ ghế
                // Bước 2: Update lại số ghế trong tblEvents
                String sqlUpdate = "UPDATE tblEvents SET availableSeats = availableSeats - ? WHERE id = ?";
                ptm = conn.prepareStatement(sqlUpdate);
                ptm.setInt(1, booking.getQuantity());
                ptm.setString(2, booking.getEventID());
                ptm.executeUpdate();
                
                // Bước 3: Insert vào tblBookings
                String sqlInsert = "INSERT INTO tblBookings(userID, eventID, quantity, totalPrice, bookingDate) VALUES(?,?,?,?,?)";
                ptm = conn.prepareStatement(sqlInsert);
                ptm.setString(1, booking.getUserID());
                ptm.setString(2, booking.getEventID());
                ptm.setInt(3, booking.getQuantity());
                ptm.setDouble(4, booking.getTotalPrice());
                ptm.setDate(5, booking.getBookingDate());
                
                int result = ptm.executeUpdate();
                if (result > 0) {
                    check = true;
                    conn.commit(); // Thành công hết thì mới LƯU
                }
            } else {
                // Không đủ ghế -> Fail
                check = false;
            }
            
        } catch (Exception e) {
            // Nếu có bất kỳ lỗi gì xảy ra -> ROLLBACK (Hoàn tác lại như chưa hề có cuộc chia ly)
            if (conn != null) conn.rollback();
            e.printStackTrace();
        } finally {
            // Bật lại AutoCommit cho các request sau
            if (conn != null) {
                conn.setAutoCommit(true); 
                conn.close();
            }
            if (ptm != null) ptm.close();
            if (rs != null) rs.close();
        }
        return check;
    }

    // 2. Chức năng xem Lịch sử (JOIN bảng)
    public List<BookingDTO> getBookingHistory(String userID) throws SQLException, ClassNotFoundException {
        List<BookingDTO> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;
        try {
            conn = DBUtils.getConnection();
            // Join để lấy thêm cái Tên sự kiện (E.name)
            String sql = "SELECT B.bookingID, B.eventID, E.name, B.quantity, B.totalPrice, B.bookingDate " +
                         "FROM tblBookings B JOIN tblEvents E ON B.eventID = E.id " +
                         "WHERE B.userID = ?";
            ptm = conn.prepareStatement(sql);
            ptm.setString(1, userID);
            rs = ptm.executeQuery();
            while (rs.next()) {
                list.add(new BookingDTO(
                    rs.getInt("bookingID"),
                    userID,
                    rs.getString("eventID"),
                    rs.getString("name"), // Lấy tên sự kiện
                    rs.getInt("quantity"),
                    rs.getDouble("totalPrice"),
                    rs.getDate("bookingDate")
                ));
            }
        } finally {
            if (rs != null) rs.close();
            if (ptm != null) ptm.close();
            if (conn != null) conn.close();
        }
        return list;
    }
}
