/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import utils.DBUtils;

/**
 *
 * @author Lenovo
 */
public class UserDAO {
    public UserDTO checkLogin(String userID, String password) throws Exception {
        Connection conn = DBUtils.getConnection();
        String sql = "SELECT fullName, roleID FROM tblUsers WHERE userID=? AND password=?";
        PreparedStatement ptm = conn.prepareStatement(sql);
        ptm.setString(1, userID);
        ptm.setString(2, password);
        ResultSet rs = ptm.executeQuery();
        if (rs.next()) return new UserDTO(userID, rs.getString("fullName"), "***", rs.getString("roleID"));
        return null;
    }

    public boolean checkDuplicate(String userID) throws Exception {
        Connection conn = DBUtils.getConnection();
        PreparedStatement ptm = conn.prepareStatement("SELECT userID FROM tblUsers WHERE userID=?");
        ptm.setString(1, userID);
        return ptm.executeQuery().next();
    }

    public boolean insertUser(UserDTO user) throws Exception {
        Connection conn = DBUtils.getConnection();
        String sql = "INSERT INTO tblUsers(userID, fullName, password, roleID) VALUES(?,?,?,?)";
        PreparedStatement ptm = conn.prepareStatement(sql);
        ptm.setString(1, user.getUserID());
        ptm.setString(2, user.getFullName());
        ptm.setString(3, "1"); // Lưu ý: Truyền password thật vào đây nhé
        ptm.setString(4, user.getRoleID());
        return ptm.executeUpdate() > 0;
    }
}
