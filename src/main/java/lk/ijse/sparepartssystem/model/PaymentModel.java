package lk.ijse.sparepartssystem.model;

import lk.ijse.sparepartssystem.db.DBConnection;
import lk.ijse.sparepartssystem.dto.PaymentDTO;

import lk.ijse.sparepartssystem.util.CrudUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PaymentModel {



    public boolean savePayment(PaymentDTO dto) throws SQLException {
        Connection con = DBConnection.getInstance().getConnection();
        String sql = "INSERT INTO payment (payment_id, order_id, customer_id, total, paid, balance, method) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement pstm = con.prepareStatement(sql);
        pstm.setString(1, dto.getPaymentId());
        pstm.setString(2, dto.getOrderId());
        pstm.setString(3, dto.getCustomerId());
        pstm.setDouble(4, dto.getTotalAmount());
        pstm.setDouble(5, dto.getPaidAmount());
        pstm.setDouble(6, dto.getBalance());
        pstm.setString(7, dto.getPaymentMethod());

        return pstm.executeUpdate() > 0;
    }

    public String getNextPaymentId() throws SQLException {
        ResultSet resultSet = CrudUtil.execute("SELECT payment_id FROM payment ORDER BY payment_id DESC LIMIT 1");
        char tableCharacter = 'P';
        if (resultSet.next()) {
            String lastId = resultSet.getString(1);
            int lastIdNumber = Integer.parseInt(lastId.substring(1));
            int nextIdNumber = lastIdNumber + 1;
            return String.format(tableCharacter + "%03d", nextIdNumber);
        }
        return tableCharacter + "001";
    }
}
