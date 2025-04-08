package lk.ijse.sparepartssystem.model;


import lk.ijse.sparepartssystem.db.DBConnection;
import lk.ijse.sparepartssystem.dto.ItemDTO;
import lk.ijse.sparepartssystem.dto.OrderDTO;
import lk.ijse.sparepartssystem.dto.OrderTotalDTO;
import lk.ijse.sparepartssystem.util.CrudUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class OrderModel {

    private final OrderDetailModel orderDetailsModel = new OrderDetailModel();






    public String getNextOrderId() throws SQLException {
        ResultSet resultSet = CrudUtil.execute("select order_id from orders order by order_id desc limit 1");
        char tableCharacter = 'O';
        if (resultSet.next()) {
            String lastId = resultSet.getString(1);
            String lastIdNumberString = lastId.substring(1);
            int lastIdNumber = Integer.parseInt(lastIdNumberString);
            int nextIdNUmber = lastIdNumber + 1;
            String nextIdString = String.format(tableCharacter + "%03d", nextIdNUmber);
            return nextIdString;
        }
        return tableCharacter + "001";
    }

    public boolean placeOrder(OrderDTO orderDTO) throws SQLException {
        Connection connection = DBConnection.getInstance().getConnection();
        try {
            connection.setAutoCommit(false);

            boolean isOrderSave = CrudUtil.execute(
                    "insert into orders values (?,?,?)",
                    orderDTO.getOrderId(),

                    orderDTO.getCustomerId(),
                    orderDTO.getOrderDate()
//                    orderDTO.getTotalAmount()
            );

            if (isOrderSave) {
                boolean isOrderDetailsSaved = orderDetailsModel.saveOrderDetailsLIst(orderDTO.getCartList());
                if (isOrderDetailsSaved) {
                    connection.commit();
                    return true;
                }
            }
            connection.rollback();
            return false;
        } catch (Exception e) {
            connection.rollback();
            return false;
        } finally {
            connection.setAutoCommit(true);
        }


    }



//    public ArrayList<String> getAllOrderId() throws SQLException {
//        ResultSet rst = CrudUtil.execute("select order_id from orders");
//        ArrayList<String> list = new ArrayList<>();
//        while (rst.next()) {
//            String id = rst.getString(1);
//            list.add(id);
//        }
//        return list;
//    }

    public String findNameById(String selectedOrderId) throws SQLException {
        ResultSet rst = CrudUtil.execute(
                "select customer_id from orders where order_id=?",
                selectedOrderId
        );

        if (rst.next()) {
            return rst.getString(1);
        }
        return null;
    }





}