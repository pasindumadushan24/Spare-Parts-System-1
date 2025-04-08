package lk.ijse.sparepartssystem.model;

import lk.ijse.sparepartssystem.dto.CartDTO;
import lk.ijse.sparepartssystem.util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


public class OrderDetailModel {




    private final ItemModel itemModel = new ItemModel();

//    public static void addTotal(double v) throws SQLException {
//        return CrudUtil.execute("INSERT INTO total VALUES (?)", v);
//    }

    public boolean saveOrderDetailsLIst(ArrayList<CartDTO> cartList) throws SQLException {
        for (CartDTO cartDTO : cartList) {
            boolean isOrderDetailsSaved = saveOrderDetail(cartDTO);
            if (!isOrderDetailsSaved) {
                return false;
            }

            boolean isItemUpdated = itemModel.reduceQty(cartDTO);
            if (!isItemUpdated) {
                return false;
            }


        }
        return true;
    }

    private boolean saveOrderDetail(CartDTO cartDTO) throws SQLException {
        return CrudUtil.execute(
                "insert into order_details values (?,?,?,?,?)",
                cartDTO.getOrderId(),
                cartDTO.getItemId(),
                cartDTO.getQty(),
                cartDTO.getUnitPrice(),
                cartDTO.getTotal()
        );
    }

}