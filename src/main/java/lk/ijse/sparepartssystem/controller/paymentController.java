package lk.ijse.sparepartssystem.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import lk.ijse.sparepartssystem.db.DBConnection;
import lk.ijse.sparepartssystem.dto.PaymentDTO;
import lk.ijse.sparepartssystem.model.OrderModel;
import lk.ijse.sparepartssystem.model.PaymentModel;
import lk.ijse.sparepartssystem.model.ReportModel;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JasperViewer;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

public class paymentController {

    @FXML
    private ComboBox<String> cmbOrderId;
    @FXML
    private ComboBox<String> cmbPaymentMethod;
    @FXML
    private TextField txtBalance;
    @FXML
    private Label lblCustomerId;
    @FXML
    private TextField txtPaidAmount;
    @FXML
    private TextField txtPaymentId;
    @FXML
    private TextField txtTotalAmount;


    PaymentModel paymentModel = new PaymentModel();
    OrderModel orderModel = new OrderModel();

    public void initialize() throws SQLException {


        txtPaidAmount.textProperty().addListener((observable, oldValue, newValue) -> {
            calculateBalance();
        });

        loadNextId();
        loadOrderId();

    }


    private void loadNextId() throws SQLException {
        String nextId = paymentModel.getNextPaymentId();
        txtPaymentId.setText(nextId);
    }

    private void calculateBalance() {
        String totalText = txtTotalAmount.getText();
        String paidText = txtPaidAmount.getText();

        if (totalText.isEmpty() || paidText.isEmpty()) {
            txtBalance.setText("");
            return;
        }

        try {
            double total = Double.parseDouble(totalText);
            double paid = Double.parseDouble(paidText);
            double balance = paid - total;
            txtBalance.setText(String.format("%.2f", balance));
        } catch (NumberFormatException e) {
            txtBalance.setText("Invaliad");
        }
    }


//    private void generatePaymentId() {
//        txtPaymentId.setText(paymentModel.generateNextPaymentId());
//    }

    @FXML
    void btnPayOn(ActionEvent event) {
        try {
            String paymentId = txtPaymentId.getText();
            String orderId = cmbOrderId.getValue();
            String customerId = lblCustomerId.getText();
            String totalText = txtTotalAmount.getText();
            String paidText = txtPaidAmount.getText();
            String method = cmbPaymentMethod.getValue();

            if (paymentId.isEmpty() || orderId == null || customerId.isEmpty() || totalText.isEmpty() || paidText.isEmpty() || method == null) {
                new Alert(Alert.AlertType.WARNING, "Please fill in all fields.").show();
                return;
            }

            double total = Double.parseDouble(totalText);
            double paid = Double.parseDouble(paidText);
            double balance = paid - total;
            txtBalance.setText(String.format("%.2f", balance));

            PaymentDTO dto = new PaymentDTO(paymentId, orderId, customerId, total, paid, balance, method);

            boolean saved = paymentModel.savePayment(dto);
            if (saved) {
                new Alert(Alert.AlertType.INFORMATION, "Payment Successful").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Payment Failed").show();
            }

        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Invalid number entered").show();
        } catch (SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Paid").show();
        }
    }


    @FXML
    void btnClear(ActionEvent event) {
//        txtPaymentId.clear();
        cmbOrderId.setValue(null);
        lblCustomerId.setText("");
        txtTotalAmount.clear();
        txtPaidAmount.clear();
        txtBalance.clear();
        cmbPaymentMethod.setValue(null);

    }



    private void loadOrderId() {
        try {
            Connection con = DBConnection.getInstance().getConnection();
            ResultSet rs = con.prepareStatement("SELECT DISTINCT order_id FROM orders").executeQuery();

            ObservableList<String> orderIdList = FXCollections.observableArrayList();
            while (rs.next()) {
                orderIdList.add(rs.getString("order_id"));
            }

            cmbOrderId.setItems(orderIdList);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    @FXML
    void cmbOrderOnAction(ActionEvent event) throws SQLException {
        String selectedOrderId = cmbOrderId.getSelectionModel().getSelectedItem();

        if (selectedOrderId == null) {
            lblCustomerId.setText("");
            return;
        }

        String selectedCustomerId = orderModel.findNameById(selectedOrderId);

        if (selectedCustomerId != null) {
            lblCustomerId.setText(selectedCustomerId);
        } else {
            lblCustomerId.setText("");
        }
    }


    @FXML
    void btnBackPage(ActionEvent event) {
        navigateBack(event, "CashierDashboard.fxml", "Cashier Dashboard");
    }

    private void navigateBack(ActionEvent event, String fxmlPath, String title) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/view/" + fxmlPath));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle(title);
            stage.centerOnScreen();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }



//    @FXML
//    void btnBackPage(ActionEvent event) {
//        try {
//            Parent root = FXMLLoader.load(getClass().getResource("/view/Dashboad.fxml"));
//            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
//            stage.setScene(new Scene(root));
//            stage.setTitle("Dashboard");
//            stage.centerOnScreen();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }

//    @FXML
//    private TextField txtTotalAmount;

    public void setTotalAmount(String amount) {
        txtTotalAmount.setText(amount);
    }





}

