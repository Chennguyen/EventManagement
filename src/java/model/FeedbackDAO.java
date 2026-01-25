/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import utils.DBUtils;

/**
 *
 * @author Lenovo
 */
public class FeedbackDAO {
    public boolean insertFeedback(String userID, String eventID, int rating, String comment) {
        Connection conn = null;
        PreparedStatement ptm = null;
        try {
            conn = DBUtils.getConnection();
            String sql = "INSERT INTO tblFeedback(userID, eventID, rating, comment, date) VALUES(?,?,?,?, GETDATE())";
            ptm = conn.prepareStatement(sql);
            ptm.setString(1, userID);
            ptm.setString(2, eventID);
            ptm.setInt(3, rating);
            ptm.setString(4, comment);
            return ptm.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        } 
        return false;
    }
}
