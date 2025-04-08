package lk.ijse.sparepartssystem.controller;

import javafx.collections.FXCollections;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import lk.ijse.sparepartssystem.dto.SupplierDTO;
import lk.ijse.sparepartssystem.dto.tm.SupplierTM;
import lk.ijse.sparepartssystem.model.SupplierModel;

import java.io.IOException;
import java.net.URL;

import java.sql.SQLException;

import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;


public class SupplierController implements Initializable {
    public Label lblSupplierId;
    public TextField txtName;
    public TextField txtEmail;
    public TextField txtContact;
    public TextField txtAddress;
    public TextField txtCompany;

    // TM - table model Ex: CustomerTM
    public TableView<SupplierTM> tblSuppliers;
    public TableColumn<SupplierTM, String> colId;
    public TableColumn<SupplierTM, String> colName;
    public TableColumn<SupplierTM, String> colEmail;
    public TableColumn<SupplierTM, String> colContact;
    public TableColumn<SupplierTM, String> colAddress;
    public TableColumn<SupplierTM, String> colCompany;

    public TextField txtSearchSupplier;


    // Create a CustomerModel object to access database-related methods (SuppllierModel class methods)
    private final SupplierModel supplierModel = new SupplierModel();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // table column and tm class properties link
        colId.setCellValueFactory(new PropertyValueFactory<>("supplierId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colContact.setCellValueFactory(new PropertyValueFactory<>("contactNo"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));
        colCompany.setCellValueFactory(new PropertyValueFactory<>("companyName"));

        try {
            loadTableData();
            loadNextId();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong.").show();
        }

        txtSearchSupplier.textProperty().addListener((observable, oldValue, newValue) -> {
            try {
                searchSupplierModel(newValue);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        });

    }


    public void btnGoSupplierOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/view/SendMailPage.fxml"));
            Parent parent = fxmlLoader.load();
            Stage stage = new Stage();
            stage.setTitle("Send Mail");
            stage.setScene(new Scene(parent));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }



    private void loadTableData() throws SQLException {
//
        tblSuppliers.setItems(FXCollections.observableArrayList(
                supplierModel.getAllSupplier().stream()
                        .map(supplierDTO -> new SupplierTM(
                                supplierDTO.getSupplierId(),
                                supplierDTO.getName(),
                                supplierDTO.getEmail(),
                                supplierDTO.getContactNo(),
                                supplierDTO.getAddress(),
                                supplierDTO.getCompanyName()
                        )).toList()
        ));
    }
    private void searchSupplierModel(String model) throws SQLException {
        if (model == null || model.trim().isEmpty()) {
            loadTableData();
            return;
        }

        List<SupplierDTO> list = supplierModel.searchSupplierModel(model); // 🔄 Also fix method call
        ObservableList<SupplierTM> obList = FXCollections.observableArrayList();

        for (SupplierDTO dto : list) {
            obList.add(new SupplierTM(
                    dto.getSupplierId(),
                    dto.getName(),
                    dto.getEmail(),
                    dto.getContactNo(),
                    dto.getAddress(),
                    dto.getCompanyName()
            ));
        }

        tblSuppliers.setItems(obList);
    }


    private void resetPage() {
        try {
            loadTableData();
            loadNextId();

            txtName.setText("");
            txtEmail.setText("");
            txtContact.setText("");
            txtAddress.setText("");
            txtCompany.setText("");
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong.").show();
        }
    }

    public void btnSaveOnAction(ActionEvent actionEvent) {
        String supplierId = lblSupplierId.getText();
        String name = txtName.getText();
        String email = txtEmail.getText();
        String contactNo = txtContact.getText();
        String address = txtAddress.getText();
        String companyName = txtCompany.getText();


        SupplierDTO supplierDTO = new SupplierDTO(
                supplierId,
                name,
                email,
                contactNo,
                address,
                companyName
        );


        try {
            boolean isSaved = supplierModel.saveSupplier(supplierDTO);

            if (isSaved) {
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Supplier saved successfully.").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Fail to save supplier.").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Fail to save supplier.").show();
        }

    }
    public void btnUpdateOnAction(ActionEvent actionEvent) {
        String supplierId = lblSupplierId.getText();
        String name = txtName.getText();
        String email = txtEmail.getText();
        String contactNo = txtContact.getText();
        String address = txtAddress.getText();
        String companyName = txtCompany.getText();

        SupplierDTO supplierDTO = new SupplierDTO(
                supplierId,
                name,
                email,
                contactNo,
                address,
                companyName

        );



        try {
            boolean isUpdated = supplierModel.updateSupplier(supplierDTO);

            if (isUpdated) {
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Supplier updated successfully.").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Fail to update Supplier.").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Fail to update Supplier.").show();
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

            String supplierId = lblSupplierId.getText();
            try {
                boolean isDeleted = supplierModel.deleteSupplier(supplierId);

                if (isDeleted) {
                    resetPage();
                    new Alert(Alert.AlertType.INFORMATION, "Supplier deleted successfully.").show();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Fail to delete supplier.").show();
                }
            } catch (Exception e) {
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR, "Fail to delete supplier.").show();
            }
        }
    }

    public void btnResetOnAction(ActionEvent actionEvent) {

        resetPage();
    }




    private void loadNextId() throws SQLException {
        String nextId = supplierModel.getNextSupplierId();
        lblSupplierId.setText(nextId);
    }

    public void onClickTable(MouseEvent mouseEvent) {
        SupplierTM selectedItem = tblSuppliers.getSelectionModel().getSelectedItem();

        if (selectedItem != null) {
            lblSupplierId.setText(selectedItem.getSupplierId());
            txtName.setText(selectedItem.getName());
            txtEmail.setText(selectedItem.getEmail());
            txtContact.setText(selectedItem.getContactNo());
            txtAddress.setText(selectedItem.getAddress());
            txtCompany.setText(selectedItem.getCompanyName());


        }
    }
}
