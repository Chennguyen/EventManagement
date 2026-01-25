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
public class EventDAO {
    public List<EventDTO> searchEvents(String keyword, String location, String minPriceStr, String maxPriceStr) throws Exception {
        List<EventDTO> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;

        try {
            conn = DBUtils.getConnection();

            // 1. Xây dựng câu SQL động
            // "WHERE 1=1" là mẹo để luôn đúng, giúp việc nối "AND..." phía sau dễ dàng hơn
            StringBuilder sql = new StringBuilder("SELECT * FROM tblEvents WHERE 1=1 ");

            // Nếu có từ khóa tên
            if (keyword != null && !keyword.trim().isEmpty()) {
                sql.append(" AND name LIKE ? ");
            }
            // Nếu có địa điểm
            if (location != null && !location.trim().isEmpty()) {
                sql.append(" AND location LIKE ? ");
            }
            // Nếu có giá min
            if (minPriceStr != null && !minPriceStr.trim().isEmpty()) {
                sql.append(" AND price >= ? ");
            }
            // Nếu có giá max
            if (maxPriceStr != null && !maxPriceStr.trim().isEmpty()) {
                sql.append(" AND price <= ? ");
            }

            ptm = conn.prepareStatement(sql.toString());

            // 2. Gán giá trị vào dấu ? (Parameter Mapping)
            // Biến index dùng để đếm thứ tự dấu ? (vì ta không biết có bao nhiêu dấu ?)
            int index = 1;

            if (keyword != null && !keyword.trim().isEmpty()) {
                ptm.setString(index++, "%" + keyword + "%");
            }
            if (location != null && !location.trim().isEmpty()) {
                ptm.setString(index++, "%" + location + "%");
            }
            if (minPriceStr != null && !minPriceStr.trim().isEmpty()) {
                ptm.setDouble(index++, Double.parseDouble(minPriceStr));
            }
            if (maxPriceStr != null && !maxPriceStr.trim().isEmpty()) {
                ptm.setDouble(index++, Double.parseDouble(maxPriceStr));
            }

            // 3. Chạy câu lệnh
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
        } finally {
            if (rs != null) rs.close();
            if (ptm != null) ptm.close();
            if (conn != null) conn.close();
        }
        return list;
    }

    public boolean deleteEvent(String id) throws Exception {
        Connection conn = DBUtils.getConnection();
        PreparedStatement ptm = conn.prepareStatement("DELETE FROM tblEvents WHERE id=?");
        ptm.setString(1, id);
        return ptm.executeUpdate() > 0;
    }

    public EventDTO getEventByID(String id) throws Exception {
        Connection conn = DBUtils.getConnection();
        PreparedStatement ptm = conn.prepareStatement("SELECT * FROM tblEvents WHERE id=?");
        ptm.setString(1, id);
        ResultSet rs = ptm.executeQuery();
        if (rs.next()) {
            return new EventDTO(rs.getString("id"), rs.getString("name"), rs.getString("location"),
                    rs.getDate("date"), rs.getDouble("price"), rs.getInt("availableSeats"));
        }
        return null;
    }

    public boolean updateEvent(EventDTO event) throws Exception {
        Connection conn = DBUtils.getConnection();
        String sql = "UPDATE tblEvents SET name=?, location=?, date=?, price=?, availableSeats=? WHERE id=?";
        PreparedStatement ptm = conn.prepareStatement(sql);
        ptm.setString(1, event.getName());
        ptm.setString(2, event.getLocation());
        ptm.setDate(3, event.getDate());
        ptm.setDouble(4, event.getPrice());
        ptm.setInt(5, event.getAvailableSeats());
        ptm.setString(6, event.getId());
        return ptm.executeUpdate() > 0;
    }
}
