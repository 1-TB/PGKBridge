package codes.vault.pgkbridge.controllers;

import codes.vault.pgkbridge.models.Config;
import codes.vault.pgkbridge.utils.FxmlHelper;
import javafx.beans.binding.Bindings;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.util.converter.IntegerStringConverter;
import javafx.util.converter.NumberStringConverter;

import java.net.URL;
import java.util.Locale;
import java.util.ResourceBundle;

public class SettingsController implements Initializable {
    @FXML public TextField hostIPField;
    @FXML public TextField binPortField;
    @FXML public TextField jarPortField;
    @FXML public TextField pkgPortField;
    @FXML public TextField localServerPortField;
    @FXML public TextField pkgFolderPathField;
    @FXML public Button saveConfigBtn;

    @Override
    public void initialize(URL location, ResourceBundle resources){
        Config conf = Config.getInstance();
        NumberStringConverter numConverter = new NumberStringConverter(Locale.US, "####");
        hostIPField.textProperty().bindBidirectional(conf.hostIPProperty());
        binPortField.textProperty().bindBidirectional(
                conf.hostBinPortProperty(),
                numConverter
        );
        jarPortField.textProperty().bindBidirectional(
                conf.hostJarPortProperty(),
                numConverter
        );
        pkgPortField.textProperty().bindBidirectional(
                conf.hostPkgPortProperty(),
                numConverter
        );
        localServerPortField.textProperty().bindBidirectional(
                conf.localServerPortProperty(),
                numConverter
        );
        pkgFolderPathField.textProperty().bindBidirectional(conf.pkgFolderPathProperty());


    }
}
