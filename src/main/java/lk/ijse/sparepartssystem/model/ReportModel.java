package lk.ijse.sparepartssystem.model;


import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.view.JasperViewer;

import java.sql.Connection;

    public class ReportModel {

        public static void showOrderReport(Connection connection) {
            try {
                JasperReport jasperReport = JasperCompileManager.compileReport("src/main/resources/Report/Parts.jrxml");
                JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, null, connection);
                JasperViewer.viewReport(jasperPrint, false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public static void showOrderDetailsReport(Connection connection) {
            try {
                JasperReport jasperReport = JasperCompileManager.compileReport("src/main/resources/Report/OrderDetails.jrxml");
                JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, null, connection);
                JasperViewer.viewReport(jasperPrint, false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
