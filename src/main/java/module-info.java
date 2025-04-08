module lk.ijse.sparepartssystem {

    //
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires lombok;
    requires net.sf.jasperreports.core;
    requires javax.mail;

    //
    opens lk.ijse.sparepartssystem.controller to javafx.fxml;
    opens lk.ijse.sparepartssystem.dto.tm to javafx.base;
    //
    exports lk.ijse.sparepartssystem;
}
