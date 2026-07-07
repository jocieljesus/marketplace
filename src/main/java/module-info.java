module com.jociel.marketplace {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.jociel.marketplace to javafx.fxml;
    exports com.jociel.marketplace;
}