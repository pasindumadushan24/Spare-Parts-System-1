package lk.ijse.sparepartssystem.model;


import lk.ijse.sparepartssystem.db.DBConnection;
import lk.ijse.sparepartssystem.dto.UserDTO;

import java.sql.*;

public class UserModel {

    public static boolean saveUser(UserDTO user) throws SQLException {
        Connection con = DBConnection.getInstance().getConnection();
        String sql = "INSERT INTO user (username, password, role) VALUES (?, ?, ?)";
        PreparedStatement stm = con.prepareStatement(sql);
        stm.setString(1, user.getUsername());
        stm.setString(2, user.getPassword());
        stm.setString(3, user.getRole());
        return stm.executeUpdate() > 0;
    }
//    public static boolean isUserExists(String username, String role) throws SQLException {
//        Connection connection = DBConnection.getInstance().getConnection();
//        String sql = "SELECT * FROM user WHERE username = ? AND role = ?";
//        PreparedStatement statement = connection.prepareStatement(sql);
//        statement.setString(1, username);
//        statement.setString(2, role);
//
//        ResultSet resultSet = statement.executeQuery();
//        return resultSet.next();
//    }

    public static boolean resetPassword(String username, String newPassword) throws SQLException {
        Connection con = DBConnection.getInstance().getConnection();
        String sql = "UPDATE user SET password = ? WHERE username = ?";
        PreparedStatement pstm = con.prepareStatement(sql);
        pstm.setString(1, newPassword);
        pstm.setString(2, username);
        return pstm.executeUpdate() > 0;
    }


    public static UserDTO searchUser(String username, String password) throws SQLException {
        Connection con = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM user WHERE username=? AND password=?";
        PreparedStatement stm = con.prepareStatement(sql);
        stm.setString(1, username);
        stm.setString(2, password);
        ResultSet rs = stm.executeQuery();
        if (rs.next()) {
            return new UserDTO(rs.getString("username"), rs.getString("password"), rs.getString("role"));
        }
        return null;
    }
}
