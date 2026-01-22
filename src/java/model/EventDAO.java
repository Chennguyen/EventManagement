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
    public List<EventDTO> getListEvent(String search) throws Exception {
        List<EventDTO> list = new ArrayList<>();
        Connection conn = DBUtils.getConnection();
        String sql = "SELECT * FROM tblEvents WHERE name LIKE ?";
        PreparedStatement ptm = conn.prepareStatement(sql);
        ptm.setString(1, "%" + search + "%");
        ResultSet rs = ptm.executeQuery();
        while (rs.next()) {
            list.add(new EventDTO(rs.getString("id"), rs.getString("name"), rs.getString("location"),
                    rs.getDate("date"), rs.getDouble("price"), rs.getInt("availableSeats")));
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
