package lk.ijse.sparepartssystem.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import lk.ijse.sparepartssystem.dto.CustomerDTO;
import lk.ijse.sparepartssystem.dto.EmployeeDTO;
import lk.ijse.sparepartssystem.dto.tm.CustomerTM;
import lk.ijse.sparepartssystem.dto.tm.EmployeeTM;
import lk.ijse.sparepartssystem.model.CustomerModel;
import lk.ijse.sparepartssystem.model.EmployeeModel;


import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.ResourceBundle;


public class EmployeeController implements Initializable {
    public Label lblEmployeeId;
    public TextField txtName;
    public TextField txtNic;
    public TextField txtEmail;
    public TextField txtPhone;


    public TableView<EmployeeTM> tblEmployee;
    public TableColumn<EmployeeTM, String> colId;
    public TableColumn<EmployeeTM, String> colName;
    public TableColumn<EmployeeTM, String> colNic;
    public TableColumn<EmployeeTM, String> colEmail;
    public TableColumn<EmployeeTM, String> colPhone;


    private final EmployeeModel employeeModel = new EmployeeModel();

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        colId.setCellValueFactory(new PropertyValueFactory<>("employeeId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colNic.setCellValueFactory(new PropertyValueFactory<>("nic"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));

        try {
            loadTableData();
            loadNextId();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong.").show();
        }
    }

    private void loadTableData() throws SQLException {

        tblEmployee.setItems(FXCollections.observableArrayList(
                employeeModel.getAllEmployee().stream()
                        .map(employeeDTO -> new EmployeeTM(
                                employeeDTO.getEmployeeId(),
                                employeeDTO.getName(),
                                employeeDTO.getNic(),
                                employeeDTO.getEmail(),
                                employeeDTO.getPhone()
                        )).toList()
        ));
    }

    private void resetPage() {
        try {
            loadTableData();
            loadNextId();

            txtName.setText("");
            txtNic.setText("");
            txtEmail.setText("");
            txtPhone.setText("");
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong.").show();
        }
    }

    public void btnSaveOnAction(ActionEvent actionEvent) {
        String employeeId = lblEmployeeId.getText();
        String name = txtName.getText();
        String nic = txtNic.getText();
        String email = txtEmail.getText();
        String phone = txtPhone.getText();


        EmployeeDTO employeeDTO = new EmployeeDTO(
                employeeId,
                name,
                nic,
                email,
                phone
        );


        try {
            boolean isSaved = employeeModel.saveEmployee(employeeDTO);

            if (isSaved) {
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Employee saved successfully.").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Fail to save Employee.").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Fail to save Employee.").show();
        }

    }
    public void btnUpdateOnAction(ActionEvent actionEvent) {
        String employeeId = lblEmployeeId.getText();
        String name = txtName.getText();
        String nic = txtNic.getText();
        String email = txtEmail.getText();
        String phone = txtPhone.getText();

        EmployeeDTO employeeDTO = new EmployeeDTO(
                employeeId,
                name,
                nic,
                email,
                phone
        );



        try {
            boolean isUpdated = employeeModel.updateEmployee(employeeDTO);

            if (isUpdated) {
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Employee updated successfully.").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Fail to update employee.").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Fail to update employee.").show();
        }
    }

    public void btnDeleteOnAction(ActionEvent actionEvent) {
        Alert alert = new Alert(
                Alert.AlertType.CONFIRMATION,
                "Are you sure ?",
                ButtonType.YES,
                ButtonType.NO
        );

        Optional<ButtonType> response = alert.showAndWait();

        if (response.isPresent() && response.get() == ButtonType.YES) {

            String employeeId = lblEmployeeId.getText();
            try {
                boolean isDeleted = employeeModel.deleteEmployee(employeeId);

                if (isDeleted) {
                    resetPage();
                    new Alert(Alert.AlertType.INFORMATION, "Employee deleted successfully.").show();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Fail to delete employee.").show();
                }
            } catch (Exception e) {
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR, "Fail to delete employee.").show();
            }
        }
    }

    public void btnResetOnAction(ActionEvent actionEvent) {

        resetPage();
    }




    private void loadNextId() throws SQLException {
        String nextId = employeeModel.getNextEmployeeId();
        lblEmployeeId.setText(nextId);
    }


    public void onClickTable(MouseEvent mouseEvent) {
        EmployeeTM selectedItem = tblEmployee.getSelectionModel().getSelectedItem();

        if (selectedItem != null) {
            lblEmployeeId.setText(selectedItem.getEmployeeId());
            txtName.setText(selectedItem.getName());
            txtNic.setText(selectedItem.getNic());
            txtEmail.setText(selectedItem.getEmail());
            txtPhone.setText(selectedItem.getPhone());


        }
    }
}
