package lk.ijse.sparepartssystem.model;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import lk.ijse.sparepartssystem.db.DBConnection;
import lk.ijse.sparepartssystem.dto.CustomerDTO;
import lk.ijse.sparepartssystem.util.CrudUtil;


import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;




public class CustomerModel {


public String getNextCustomerId() throws SQLException {

    ResultSet resultSet = CrudUtil.execute(
            "SELECT customer_id FROM customer WHERE customer_id LIKE 'C%' ORDER BY customer_id DESC LIMIT 1"
    );

    if (resultSet.next()) {
        String lastId = resultSet.getString(1); // e.g., "C002"
        String lastIdNumberString = lastId.substring(1); // "002"
        int lastIdNumber = Integer.parseInt(lastIdNumberString); // 2
        int nextIdNumber = lastIdNumber + 1; // 3
        return String.format("C%03d", nextIdNumber); // "C003"
    }


    return "C001";
}





    public boolean saveCustomer(CustomerDTO customerDTO) throws SQLException {

        return CrudUtil.execute(
                "insert into customer values (?,?,?,?,?)",
                customerDTO.getCustomerId(),
                customerDTO.getName(),
                customerDTO.getNic(),
                customerDTO.getEmail(),
                customerDTO.getPhone()
        );
    }
    public boolean updateCustomer(CustomerDTO customerDTO) throws SQLException {

        return CrudUtil.execute(
                "update customer set name=?, nic=?, email=?, phone=? where customer_id=?",
                customerDTO.getName(),
                customerDTO.getNic(),
                customerDTO.getEmail(),
                customerDTO.getPhone(),
                customerDTO.getCustomerId()
        );
    }
    public boolean deleteCustomer(String customerId) throws SQLException {
        return CrudUtil.execute(
                "delete from customer where customer_id=?",
                customerId
        );
    }

    public ArrayList<CustomerDTO> getAllCustomer() throws SQLException {

        ResultSet resultSet = CrudUtil.execute("select * from customer");

        ArrayList<CustomerDTO> customerDTOArrayList = new ArrayList<>();
        while (resultSet.next()) {
            CustomerDTO customerDTO = new CustomerDTO(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4),
                    resultSet.getString(5)
            );
            customerDTOArrayList.add(customerDTO);
        }

        return customerDTOArrayList;
    }

    public ArrayList<String> getAllCustomerId() throws SQLException {
        ResultSet rst = CrudUtil.execute("select customer_id from customer");
        ArrayList<String> list = new ArrayList<>();
        while (rst.next()) {
            String id = rst.getString(1);
            list.add(id);
        }
        return list;
    }

    public String findNameById(String selectedCustomerId) throws SQLException {
        ResultSet rst = CrudUtil.execute(
                "select name from customer where customer_id=?",
                selectedCustomerId
        );

        if (rst.next()) {
            return rst.getString(1);
        }
        return null;
    }
}
