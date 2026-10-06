module indie.avishek3 {
    requires javafx.controls;
    requires javafx.fxml;

    opens indie.avishek3 to javafx.fxml;
    exports indie.avishek3;
}
