package lk.ijse.sparepartssystem.model;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import lk.ijse.sparepartssystem.db.DBConnection;
import lk.ijse.sparepartssystem.dto.CustomerDTO;
import lk.ijse.sparepartssystem.dto.ItemDTO;
import lk.ijse.sparepartssystem.dto.SupplierDTO;
import lk.ijse.sparepartssystem.util.CrudUtil;


import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class SupplierModel {

    public String getNextSupplierId() throws SQLException {
//        Connection connection = DBConnection.getInstance().getConnection();
//        PreparedStatement pst = connection.prepareStatement(
//                "select customer_id from customer order by customer_id desc limit 1"
//        );
//        ResultSet resultSet = pst.executeQuery();
        ResultSet resultSet = CrudUtil.execute("select supplier_id from supplier order by supplier_id desc limit 1");
        char tableCharacter = 'S'; // Use any character Ex:- customer table for C, item table for I
        if (resultSet.next()) {
            String lastId = resultSet.getString(1); // "C001"
            String lastIdNumberString = lastId.substring(1); // "001"
            int lastIdNumber = Integer.parseInt(lastIdNumberString); // 1
            int nextIdNUmber = lastIdNumber + 1; // 2
            String nextIdString = String.format(tableCharacter + "%03d", nextIdNUmber); // "C002"
            return nextIdString;
        }
        // No data recode in table so return initial primary key
        return tableCharacter + "001";
    }

    public boolean saveSupplier(SupplierDTO supplierDTO) throws SQLException {
//
        return CrudUtil.execute(
                "insert into supplier values (?,?,?,?,?,?)",
                supplierDTO.getSupplierId(),
                supplierDTO.getName(),
                supplierDTO.getEmail(),
                supplierDTO.getContactNo(),
                supplierDTO.getAddress(),
                supplierDTO.getCompanyName()
        );
    }
    public boolean updateSupplier(SupplierDTO supplierDTO) throws SQLException {
//       search by customerDTO.getCustomerId()
//       update all data
        return CrudUtil.execute(
                "update supplier set name=?, email=?, contact_no=?, address=?, company_name=? where supplier_id=?",
                supplierDTO.getName(),
                supplierDTO.getEmail(),
                supplierDTO.getContactNo(),
                supplierDTO.getAddress(),
                supplierDTO.getCompanyName(),
                supplierDTO.getSupplierId()
        );
    }
    public boolean deleteSupplier(String supplierId) throws SQLException {
        return CrudUtil.execute(
                "delete from supplier where supplier_id=?",
                supplierId
        );
    }



    public static List<SupplierDTO> searchSupplierModel(String keyword) throws SQLException {
        List<SupplierDTO> list = new ArrayList<>();
        String sql = "SELECT * FROM supplier WHERE company_name LIKE ?";
        PreparedStatement ps = DBConnection.getInstance().getConnection().prepareStatement(sql);
        ps.setString(1, "%" + keyword + "%");
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            list.add(new SupplierDTO(
                    rs.getString("supplier_id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("contact_no"),
                    rs.getString("address"),
                    rs.getString("company_name")
            ));
        }

        return list;
    }


    public ArrayList<SupplierDTO> getAllSupplier() throws SQLException {
//        Connection connection = DBConnection.getInstance().getConnection();
//        PreparedStatement pst = connection.prepareStatement("select * from customer");
        ResultSet resultSet = CrudUtil.execute("select * from supplier");

        ArrayList<SupplierDTO> supplierDTOArrayList = new ArrayList<>();
        while (resultSet.next()) {
            SupplierDTO supplierDTO = new SupplierDTO(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4),
                    resultSet.getString(5),
                    resultSet.getString(6)
            );
            supplierDTOArrayList.add(supplierDTO);
        }

        return supplierDTOArrayList;
    }

}
