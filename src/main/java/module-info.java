module codes.vault.pgkbridge {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.google.gson;
    requires java.prefs;
    requires java.net.http;


    opens codes.vault.pgkbridge to javafx.fxml;
    exports codes.vault.pgkbridge;
    exports codes.vault.pgkbridge.controllers;
    opens codes.vault.pgkbridge.controllers to javafx.fxml;
}