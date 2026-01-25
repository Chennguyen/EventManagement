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
public class StatsDAO {
    public List<EventStatsDTO> getRevenueStats() throws Exception {
        List<EventStatsDTO> list = new ArrayList<>();
        Connection conn = DBUtils.getConnection();
        
        // Query gom nhóm theo tên sự kiện để tính tổng tiền
        String sql = "SELECT E.name, SUM(B.quantity) as Sold, SUM(B.totalPrice) as Revenue " +
                     "FROM tblBookings B JOIN tblEvents E ON B.eventID = E.id " +
                     "GROUP BY E.name";
                     
        PreparedStatement ptm = conn.prepareStatement(sql);
        ResultSet rs = ptm.executeQuery();
        while(rs.next()){
            list.add(new EventStatsDTO(
                rs.getString("name"),
                rs.getInt("Sold"),
                rs.getDouble("Revenue")
            ));
        }
        conn.close();
        return list;
    }
}
