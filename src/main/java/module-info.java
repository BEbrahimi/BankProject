module com.studentbank {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;
    requires java.desktop;
    requires java.sql;
    requires javafx.graphics;


    opens com to javafx.fxml;
    exports com;
    exports com.Controllers.client;
    opens com.Controllers.client to javafx.fxml;
    exports com.Controllers.Admin;
    opens com.Controllers.Admin to javafx.fxml;
}