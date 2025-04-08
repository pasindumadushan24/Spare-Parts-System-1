package lk.ijse.sparepartssystem;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import lk.ijse.sparepartssystem.db.DBConnection;


public class AppInitializer extends Application {
    public static void main(String[] args) {
        launch(args);

//        new DBConnection();
//        DBConnection.getInstance();
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        Parent parent = FXMLLoader.load(getClass().getResource("/view/LoginPage.fxml"));
//        Image image = new Image("/images/logo.png");

       Image icon = new Image(getClass().getResourceAsStream("/images/remove the backgroun.jpg"));

        Scene scene = new Scene(parent);

        primaryStage.setScene(scene);
        primaryStage.setTitle("SpareParts");
        primaryStage.show();
//        primaryStage.getIcons().add(image);
    primaryStage.getIcons().add(icon);
    primaryStage.setResizable(true);




    }
}
