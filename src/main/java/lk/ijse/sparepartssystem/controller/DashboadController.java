package lk.ijse.sparepartssystem.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import lk.ijse.sparepartssystem.db.DBConnection;
import lk.ijse.sparepartssystem.model.ReportModel;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.util.ResourceBundle;



public class DashboadController implements Initializable {

    public Button btnSupplier;
    public Button btnCustomer;
    public Button btnOrder;
    public Button btnItem;
    public Button btnReport;
    public Button btnLogout;
    public AnchorPane ancMainContainer;
    public Button btnEmployee;
    public Button btnForgetPassword;


    @Override
    public void initialize(URL location, ResourceBundle resources) {

        navigateTo("/view/OrderPage.fxml");
        addZoomEffect(btnSupplier);
        addZoomEffect(btnCustomer);
        addZoomEffect(btnOrder);
        addZoomEffect(btnItem);
        addZoomEffect(btnReport);
        addZoomEffect(btnLogout);
        addZoomEffect(btnEmployee);
        addZoomEffect(btnForgetPassword);

    }



    public void btnGoCustomerPageOnAction(ActionEvent actionEvent) {
        navigateTo("/view/CustomerPage.fxml");
    }

    public void btnGoItemPageOnAction(ActionEvent actionEvent) {
        navigateTo("/view/ItemPage.fxml");
    }

    public void btnGoOrderPageOnAction(ActionEvent actionEvent) {
        navigateTo("/view/OrderPage.fxml");
    }

    public void btnGoOEmployeeOnAction(ActionEvent actionEvent) {
        navigateTo("/view/Employee.fxml");
    }

        public void btnFullReportOnAction(ActionEvent event) {
            try {
                Connection connection = DBConnection.getInstance().getConnection();
                ReportModel.showOrderReport(connection);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    public void btnGoForgetPasswordOnAction(ActionEvent actionEvent) {
        navigateTo("/view/ForgetPassword.fxml");
    }






    public void btnGoSupplierPageOnAction(ActionEvent actionEvent) {

        navigateTo("/view/SupplierPage.fxml");

//        addZoomEffect(btnItem);

    }

    public void btnGoLogoutPageOnAction(ActionEvent actionEvent) {
        try {

            AnchorPane loginPane = FXMLLoader.load(getClass().getResource("/view/LoginPage.fxml"));


            javafx.scene.Scene scene = new javafx.scene.Scene(loginPane);
            javafx.stage.Stage stage = new javafx.stage.Stage();
            stage.setScene(scene);
            stage.setTitle("Login");
            stage.show();


            javafx.stage.Stage currentStage = (javafx.stage.Stage) ancMainContainer.getScene().getWindow();
            currentStage.close();

        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Unable to load Login Page..!").show();
            e.printStackTrace();
        }
    }








    private void navigateTo(String path) {
        try {
            ancMainContainer.getChildren().clear();

            AnchorPane anchorPane = FXMLLoader.load(getClass().getResource(path));

            anchorPane.prefWidthProperty().bind(ancMainContainer.widthProperty());
            anchorPane.prefHeightProperty().bind(ancMainContainer.heightProperty());

            ancMainContainer.getChildren().add(anchorPane);
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Page not found..!").show();
            e.printStackTrace();
        }
    }

    private void addZoomEffect(Button button) {
        button.setOnMouseEntered(event -> {
            button.setScaleX(1.1);
            button.setScaleY(1.1);
        });

        button.setOnMouseExited(event -> {
            button.setScaleX(1.0);
            button.setScaleY(1.0);
        });
    }





}
