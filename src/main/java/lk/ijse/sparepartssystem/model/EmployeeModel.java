package lk.ijse.sparepartssystem.model;



import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import lk.ijse.sparepartssystem.db.DBConnection;
import lk.ijse.sparepartssystem.dto.CustomerDTO;
import lk.ijse.sparepartssystem.dto.EmployeeDTO;
import lk.ijse.sparepartssystem.util.CrudUtil;


import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;




public class EmployeeModel {


    public String getNextEmployeeId() throws SQLException {
        ResultSet resultSet = CrudUtil.execute(
                "SELECT employee_id FROM employee WHERE employee_id LIKE 'E%' ORDER BY employee_id DESC LIMIT 1"
        );

        if (resultSet.next()) {
            String lastId = resultSet.getString(1); // e.g., "E002"
            String lastIdNumberString = lastId.substring(1); // "002"
            int lastIdNumber = Integer.parseInt(lastIdNumberString); // 2
            int nextIdNumber = lastIdNumber + 1; // 3
            return String.format("E%03d", nextIdNumber); // "E003"
        }


        return "E001";
    }






    public boolean saveEmployee(EmployeeDTO employeeDTO) throws SQLException {

        return CrudUtil.execute(
                "insert into employee values (?,?,?,?,?)",
                employeeDTO.getEmployeeId(),
                employeeDTO.getName(),
                employeeDTO.getNic(),
                employeeDTO.getEmail(),
                employeeDTO.getPhone()
        );
    }
    public boolean updateEmployee(EmployeeDTO employeeDTO) throws SQLException {

        return CrudUtil.execute(
                "update employee set name=?, nic=?, email=?, phone=? where employee_id=?",
                employeeDTO.getName(),
                employeeDTO.getNic(),
                employeeDTO.getEmail(),
                employeeDTO.getPhone(),
                employeeDTO.getEmployeeId()
        );
    }
    public boolean deleteEmployee(String employeeId) throws SQLException {
        return CrudUtil.execute(
                "delete from employee where employee_id=?",
                employeeId
        );
    }

    public ArrayList<EmployeeDTO> getAllEmployee() throws SQLException {
//        Connection connection = DBConnection.getInstance().getConnection();
//        PreparedStatement pst = connection.prepareStatement("select * from customer");
        ResultSet resultSet = CrudUtil.execute("select * from employee");

        ArrayList<EmployeeDTO> employeeDTOArrayList = new ArrayList<>();
        while (resultSet.next()) {
            EmployeeDTO employeeDTO = new EmployeeDTO(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4),
                    resultSet.getString(5)
            );
            employeeDTOArrayList.add(employeeDTO);
        }

        return employeeDTOArrayList;
    }

}
