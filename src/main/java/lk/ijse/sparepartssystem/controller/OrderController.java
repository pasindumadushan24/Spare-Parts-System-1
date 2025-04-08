package lk.ijse.sparepartssystem.controller;

import lk.ijse.sparepartssystem.controller.paymentController;  // Correct import with uppercase P

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import lk.ijse.sparepartssystem.db.DBConnection;
import lk.ijse.sparepartssystem.dto.*;
import lk.ijse.sparepartssystem.dto.tm.CartTM;
import lk.ijse.sparepartssystem.model.*;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class OrderController implements Initializable {

    @FXML
    private ComboBox<String> cmbCustomerId;

    @FXML
    private ComboBox<String> cmbItemId;

    @FXML
    private TableColumn<?, ?> colAction;

    @FXML
    private TableColumn<CartTM, String> colItemId;

    @FXML
    private TableColumn<CartTM, String> colName;

    @FXML
    private TableColumn<CartTM, Double> colPrice;

    @FXML
    private TableColumn<CartTM, Integer> colQuantity;

    @FXML
    private TableColumn<CartTM, Double> colTotal;

    @FXML
    private TableView<CartTM> tblCart;

    @FXML
    private Label lblCustomerName;

    @FXML
    private Label lblItemName;

    @FXML
    private Label lblItemPrice;

    @FXML
    private Label lblItemQty;

    @FXML
    private Label lblOrderId;

    @FXML
    private Label orderDate;

    @FXML
    private TextField txtsum;

    @FXML
    private TextField txtAddToCartQty;

    private final OrderModel orderModel = new OrderModel();
    private final CustomerModel customerModel = new CustomerModel();
    private final ItemModel itemModel = new ItemModel();

    private final ObservableList<CartTM> cartData = FXCollections.observableArrayList();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setCellValues();
        try {
            refreshPage();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load data..!").show();
        }
    }

    private void setCellValues() {
        colItemId.setCellValueFactory(new PropertyValueFactory<>("itemId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("cartQty"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("total"));
        colAction.setCellValueFactory(new PropertyValueFactory<>("btnRemove"));
        tblCart.setItems(cartData);
    }

    private void refreshPage() throws SQLException {
        lblOrderId.setText(orderModel.getNextOrderId());
        orderDate.setText(LocalDate.now().toString());
        loadCustomerId();
        loadItemId();
        clearLabelsAndFields();
        cartData.clear();
        tblCart.refresh();
        updateCartTotal();
    }

    private void clearLabelsAndFields() {
        lblCustomerName.setText("");
        lblItemName.setText("");
        lblItemPrice.setText("");
        lblItemQty.setText("");
        txtAddToCartQty.clear();
    }

    private void loadItemId() throws SQLException {
        ArrayList<String> itemIdList = itemModel.getAllItemId();
        cmbItemId.setItems(FXCollections.observableArrayList(itemIdList));
    }

    private void loadCustomerId() throws SQLException {
        ArrayList<String> customerIdList = customerModel.getAllCustomerId();
        cmbCustomerId.setItems(FXCollections.observableArrayList(customerIdList));
    }

    private void updateCartTotal() {
        double total = 0;
        for (CartTM cart : cartData) {
            total += cart.getTotal();
        }
        txtsum.setText(String.format("%.2f", total));
    }

    @FXML
    void btnAddToCartOnAction(ActionEvent event) throws SQLException {
        String selectedItemId = cmbItemId.getSelectionModel().getSelectedItem();
        String cartQtyString = txtAddToCartQty.getText();

        if (selectedItemId == null) {
            new Alert(Alert.AlertType.WARNING, "Please select item..!").show();
            return;
        }

        if (cartQtyString == null || !cartQtyString.matches("^[0-9]+$")) {
            new Alert(Alert.AlertType.WARNING, "Please enter a valid quantity..!").show();
            return;
        }

        int cartQty = Integer.parseInt(cartQtyString);

        if (cartQty <= 0) {
            new Alert(Alert.AlertType.WARNING, "Quantity must be greater than zero..!").show();
            return;
        }

        String itemQtyOnStockString = lblItemQty.getText();
        if (itemQtyOnStockString == null || itemQtyOnStockString.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Item stock information unavailable..!").show();
            return;
        }

        int itemQtyOnStock = Integer.parseInt(itemQtyOnStockString);
        if (itemQtyOnStock < cartQty) {
            new Alert(Alert.AlertType.WARNING, "Not enough item quantity in stock..!").show();
            return;
        }

        String itemName = lblItemName.getText();
        double itemUnitPrice = Double.parseDouble(lblItemPrice.getText());
        double total = itemUnitPrice * cartQty;

        for (CartTM cartTM : cartData) {
            if (cartTM.getItemId().equals(selectedItemId)) {
                int newQty = cartTM.getCartQty() + cartQty;
                if (itemQtyOnStock < newQty) {
                    new Alert(Alert.AlertType.WARNING, "Not enough item quantity in stock..!").show();
                    return;
                }
                cartTM.setCartQty(newQty);
                cartTM.setTotal(newQty * itemUnitPrice);
//                OrderDetailModel.addTotal(newQty * itemUnitPrice);
                txtAddToCartQty.clear();
                tblCart.refresh();
                updateCartTotal();
                return;
            }
        }

        Button removeBtn = new Button("Remove");
        CartTM cartTM = new CartTM(selectedItemId, itemName, cartQty, itemUnitPrice, total, removeBtn);

        removeBtn.setOnAction(action -> {
            cartData.remove(cartTM);
            tblCart.refresh();
            updateCartTotal();
        });

        cartData.add(cartTM);
        txtAddToCartQty.clear();
        updateCartTotal();
    }

    public void btnPlaceOrderOnAction(ActionEvent event) {
        if (tblCart.getItems().isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please add item to cart..!").show();
            return;
        }

        String selectedCustomerId = cmbCustomerId.getSelectionModel().getSelectedItem();
        if (selectedCustomerId == null || selectedCustomerId.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please select customer for placing order..!").show();
            return;
        }

        String orderId = lblOrderId.getText();
        Date dateOfOrder = Date.valueOf(orderDate.getText());
        ArrayList<CartDTO> cartList = new ArrayList<>();

        for (CartTM cartTM : cartData) {
            cartList.add(new CartDTO(orderId, cartTM.getItemId(), cartTM.getCartQty(), cartTM.getUnitPrice(), cartTM.getTotal()));
        }

        OrderDTO orderDTO = new OrderDTO(orderId, selectedCustomerId, dateOfOrder, cartList);

        try {
            boolean isSaved = orderModel.placeOrder(orderDTO);
            if (isSaved) {
                new Alert(Alert.AlertType.INFORMATION, "Order saved successfully.").show();
                navigateToPaymentPage(); // Call the updated method here
                refreshPage();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to save order..!").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error occurred while saving order..!").show();
        }
    }

    public void btnResetOnAction(ActionEvent event) {
        try {
            refreshPage();
        } catch (SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to reset form..!").show();
        }
    }

    @FXML
    void cmbCustomerOnAction(ActionEvent event) throws SQLException {
        String selectedCustomerId = cmbCustomerId.getSelectionModel().getSelectedItem();
        lblCustomerName.setText(selectedCustomerId == null ? "" : customerModel.findNameById(selectedCustomerId));
    }

    @FXML
    void cmbItemOnAction(ActionEvent event) throws SQLException {
        String selectedItemId = cmbItemId.getSelectionModel().getSelectedItem();

        if (selectedItemId == null) {
            lblItemName.setText("");
            lblItemQty.setText("");
            lblItemPrice.setText("");
            return;
        }

        ItemDTO itemDTO = itemModel.findById(selectedItemId);

        if (itemDTO != null) {
            lblItemName.setText(itemDTO.getDes());
            lblItemQty.setText(String.valueOf(itemDTO.getQoh()));
            lblItemPrice.setText(String.valueOf(itemDTO.getPrice()));
        } else {
            lblItemName.setText("");
            lblItemQty.setText("");
            lblItemPrice.setText("");
        }
    }

    public void txtqtyonAction(ActionEvent actionEvent) throws SQLException {
        btnAddToCartOnAction(actionEvent);
    }

    @FXML
    private void navigateToPaymentPage() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/PaymentPageNew.fxml"));
            Parent root = loader.load();

            paymentController PaymentController = loader.getController();  // Correct class name
            PaymentController.setTotalAmount(txtsum.getText()); // Pass the total amount

            Stage stage = (Stage) tblCart.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Payment Page");
            stage.centerOnScreen();
        } catch (IOException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Navigation Failed!").show();
        }
    }



    public void btnOrderDetailsOnAction(ActionEvent event) {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            ReportModel.showOrderDetailsReport(connection);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
