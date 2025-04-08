package lk.ijse.sparepartssystem.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import lk.ijse.sparepartssystem.db.DBConnection;
import lk.ijse.sparepartssystem.dto.ItemDTO;
import lk.ijse.sparepartssystem.dto.tm.ItemTM;
import lk.ijse.sparepartssystem.model.ItemModel;

import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.*;

public class ItemController implements Initializable {

    public Label lblItemCode;
    public TextField txtDes;
    public TextField txtVehical;
    public TextField txtCountry;
    public TextField txtPrice;
    public TextField txtQoh;

    public TableView<ItemTM> tblItem;
    public TableColumn<ItemTM, String> colCode;
    public TableColumn<ItemTM, String> colDes;
    public TableColumn<ItemTM, String> colVehical;
    public TableColumn<ItemTM, String> colCountry;
    public TableColumn<ItemTM, String> colPrice;
    public TableColumn<ItemTM, String> colQoh;

    public TextField txtSearch;

    private final ItemModel itemModel = new ItemModel();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        colCode.setCellValueFactory(new PropertyValueFactory<>("itemId"));
        colDes.setCellValueFactory(new PropertyValueFactory<>("des"));
        colVehical.setCellValueFactory(new PropertyValueFactory<>("vehical"));
        colCountry.setCellValueFactory(new PropertyValueFactory<>("country"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        colQoh.setCellValueFactory(new PropertyValueFactory<>("qoh"));

        try {
            loadTableData();
            loadNextId();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong.").show();
        }

        txtSearch.textProperty().addListener((observable, oldValue, newValue) -> {
            try {
                searchVehicleModel(newValue);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        });
    }

    private void loadTableData() throws SQLException {
        tblItem.setItems(FXCollections.observableArrayList(
                itemModel.getAllItem().stream()
                        .map(itemDTO -> new ItemTM(
                                itemDTO.getItemId(),
                                itemDTO.getDes(),
                                itemDTO.getVehical(),
                                itemDTO.getCountry(),
                                itemDTO.getPrice(),
                                itemDTO.getQoh()
                        )).toList()
        ));
    }

    private void loadNextId() throws SQLException {
        String nextId = itemModel.getNextItemId();
        lblItemCode.setText(nextId);
    }

    private void resetPage() {
        try {
            loadTableData();
            loadNextId();

            txtDes.clear();
            txtVehical.clear();
            txtCountry.clear();
            txtPrice.clear();
            txtQoh.clear();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong.").show();
        }
    }

    public void btnSaveOnAction(ActionEvent actionEvent) {
        ItemDTO itemDTO = new ItemDTO(
                lblItemCode.getText(),
                txtDes.getText(),
                txtVehical.getText(),
                txtCountry.getText(),
                txtPrice.getText(),
                txtQoh.getText()
        );

        try {
            boolean isSaved = itemModel.saveItem(itemDTO);
            if (isSaved) {
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Item saved successfully.").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Fail to save Item.").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Fail to save Item.").show();
        }
    }

    public void btnUpdateOnAction(ActionEvent actionEvent) {
        ItemDTO itemDTO = new ItemDTO(
                lblItemCode.getText(),
                txtDes.getText(),
                txtVehical.getText(),
                txtCountry.getText(),
                txtPrice.getText(),
                txtQoh.getText()
        );

        try {
            boolean isUpdated = itemModel.updateItem(itemDTO);
            if (isUpdated) {
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Item updated successfully.").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Fail to update item.").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Fail to update item.").show();
        }
    }

    public void btnDeleteOnAction(ActionEvent actionEvent) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure?", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> response = alert.showAndWait();

        if (response.isPresent() && response.get() == ButtonType.YES) {
            try {
                boolean isDeleted = itemModel.deleteItem(lblItemCode.getText());
                if (isDeleted) {
                    resetPage();
                    new Alert(Alert.AlertType.INFORMATION, "Item deleted successfully.").show();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Fail to delete item.").show();
                }
            } catch (Exception e) {
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR, "Fail to delete item.").show();
            }
        }
    }

    public void btnResetOnAction(ActionEvent actionEvent) {
        resetPage();
    }

    private void searchVehicleModel(String model) throws SQLException {
        if (model == null || model.trim().isEmpty()) {
            loadTableData();
            return;
        }

        List<ItemDTO> list = ItemModel.searchItemModel(model);
        ObservableList<ItemTM> obList = FXCollections.observableArrayList();

        for (ItemDTO dto : list) {
            obList.add(new ItemTM(
                    dto.getItemId(),
                    dto.getDes(),
                    dto.getVehical(),
                    dto.getCountry(),
                    dto.getPrice(),
                    dto.getQoh()
            ));
        }

        tblItem.setItems(obList);
    }

    public void onClickTable(MouseEvent mouseEvent) {
        ItemTM selectedItem = tblItem.getSelectionModel().getSelectedItem();

        if (selectedItem != null) {
            lblItemCode.setText(selectedItem.getItemId());
            txtDes.setText(selectedItem.getDes());
            txtVehical.setText(selectedItem.getVehical());
            txtCountry.setText(selectedItem.getCountry());
            txtPrice.setText(selectedItem.getPrice());
            txtQoh.setText(selectedItem.getQoh());
        }
    }
}
