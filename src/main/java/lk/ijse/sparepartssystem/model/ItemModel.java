package lk.ijse.sparepartssystem.model;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import lk.ijse.sparepartssystem.db.DBConnection;
import lk.ijse.sparepartssystem.dto.CartDTO;
import lk.ijse.sparepartssystem.dto.ItemDTO;
import lk.ijse.sparepartssystem.util.CrudUtil;

public class ItemModel {

    public String getNextItemId() throws SQLException {
        ResultSet resultSet = CrudUtil.execute("SELECT item_id FROM item ORDER BY item_id DESC LIMIT 1");
        char tableCharacter = 'I'; // For item
        if (resultSet.next()) {
            String lastId = resultSet.getString(1); // e.g., "I001"
            int lastIdNumber = Integer.parseInt(lastId.substring(1)); // Extract "001" -> 1
            int nextIdNumber = lastIdNumber + 1;
            return String.format(tableCharacter + "%03d", nextIdNumber); // e.g., "I002"
        }
        return tableCharacter + "001"; // If no records yet
    }

    public boolean saveItem(ItemDTO itemDTO) throws SQLException {
        return CrudUtil.execute(
                "INSERT INTO item (item_id, des, vehical , country, price, qoh) VALUES (?,?,?,?,?,?)",
                itemDTO.getItemId(),
                itemDTO.getDes(),
                itemDTO.getVehical(),
                itemDTO.getCountry(),
                itemDTO.getPrice(),
                itemDTO.getQoh()
        );
    }

    public boolean updateItem(ItemDTO itemDTO) throws SQLException {
        return CrudUtil.execute(
                "UPDATE item SET des=?, vehical=? , country=?, price=?, qoh=? WHERE item_id=?",
                itemDTO.getDes(),
                itemDTO.getVehical(),
                itemDTO.getCountry(),
                itemDTO.getPrice(),
                itemDTO.getQoh(),
                itemDTO.getItemId()
        );
    }

    public boolean deleteItem(String itemId) throws SQLException {
        return CrudUtil.execute(
                "DELETE FROM item WHERE item_id=?",
                itemId
        );
    }

    public ArrayList<ItemDTO> getAllItem() throws SQLException {
        ResultSet resultSet = CrudUtil.execute("SELECT * FROM item");
        ArrayList<ItemDTO> itemDTOArrayList = new ArrayList<>();
        while (resultSet.next()) {
            itemDTOArrayList.add(new ItemDTO(
                    resultSet.getString("item_id"),
                    resultSet.getString("des"),
                    resultSet.getString("vehical"),
                    resultSet.getString("country"),
                    resultSet.getString("price"),
                    resultSet.getString("qoh")
            ));
        }
        return itemDTOArrayList;
    }

    public ArrayList<String> getAllItemId() throws SQLException {
        ResultSet rst = CrudUtil.execute("SELECT item_id FROM item");
        ArrayList<String> list = new ArrayList<>();
        while (rst.next()) {
            list.add(rst.getString("item_id"));
        }
        return list;
    }

    public ItemDTO findById(String selectedItemId) throws SQLException {
        ResultSet rst = CrudUtil.execute(
                "SELECT * FROM item WHERE item_id=?",
                selectedItemId
        );
        if (rst.next()) {
            return new ItemDTO(
                    rst.getString("item_id"),
                    rst.getString("des"),
                    rst.getString("vehical"),
                    rst.getString("country"),
                    rst.getString("price"),
                    rst.getString("qoh")
            );
        }
        return null;
    }

    public static List<ItemDTO> searchItemModel(String keyword) throws SQLException {
        List<ItemDTO> list = new ArrayList<>();
        String sql = "SELECT * FROM item WHERE vehical LIKE ?";
        PreparedStatement ps = DBConnection.getInstance().getConnection().prepareStatement(sql);
        ps.setString(1, "%" + keyword + "%");
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            list.add(new ItemDTO(
                    rs.getString("item_id"),
                    rs.getString("des"),
                    rs.getString("vehical"),
                    rs.getString("country"),
                    rs.getString("price"),
                    rs.getString("qoh")
            ));
        }

        return list;
    }

    public boolean reduceQty(CartDTO cartDTO) throws SQLException {
        return CrudUtil.execute(
                "UPDATE item SET qoh = qoh - ? WHERE item_id = ?",
                cartDTO.getQty(),
                cartDTO.getItemId()
        );
    }
}
