/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import utils.DBUtils;

/**
 *
 * @author Lenovo
 */
public class DiscountDAO {
    public int getDiscount(String code) {
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;
        int discount = 0;
        
        try {
            conn = DBUtils.getConnection();
            String sql = "SELECT discountPercent, expiryDate, quantity FROM tblDiscounts WHERE codeID = ?";
            ptm = conn.prepareStatement(sql);
            ptm.setString(1, code);
            rs = ptm.executeQuery();
            
            if (rs.next()) {
                int percent = rs.getInt("discountPercent");
                Date expiry = rs.getDate("expiryDate");
                int qty = rs.getInt("quantity");
                
                // Lấy ngày hiện tại
                Date today = new Date(System.currentTimeMillis());
                
                // Logic check: Phải còn hạn (expiry >= today) VÀ còn số lượng (qty > 0)
                // Lưu ý: after/before của Date so sánh mili giây, nên dùng !today.after(expiry) an toàn hơn
                if (qty > 0 && !today.after(expiry)) {
                    discount = percent;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Bro nhớ đóng kết nối (conn, ptm, rs) ở đây nhé
        }
        return discount;
    }

    // 2. Trừ số lượng mã sau khi dùng thành công
    public boolean decreaseQuantity(String code) {
        Connection conn = null;
        PreparedStatement ptm = null;
        try {
            conn = DBUtils.getConnection();
            String sql = "UPDATE tblDiscounts SET quantity = quantity - 1 WHERE codeID = ?";
            ptm = conn.prepareStatement(sql);
            ptm.setString(1, code);
            return ptm.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
