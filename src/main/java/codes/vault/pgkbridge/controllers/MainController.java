package codes.vault.pgkbridge.controllers;

import codes.vault.pgkbridge.utils.fxmlHelper;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.AnchorPane;

import java.net.URL;
import java.util.ResourceBundle;

import static codes.vault.pgkbridge.utils.fxmlHelper.loadViewIntoPane;

public class MainController implements Initializable {
    //Fxml
    @FXML private TabPane tabPane;
    @FXML private AnchorPane payloadPane;
    @FXML private AnchorPane pkgPane;
    @FXML private AnchorPane settingsPane;
    @FXML private AnchorPane aboutPane;

    //
    private boolean payloadLoaded = false;
    private boolean pkgLoaded = false;
    private boolean settingsLoaded = false;
    private boolean aboutLoaded = false;

    @Override
    public void initialize(URL location, ResourceBundle resources){
        loadViewIntoPane("fxml/payload-view.fxml", payloadPane);
        payloadLoaded = true;
        tabPane.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldTab, newTab) -> loadTabContentOnDemand(newTab)
        );

    }

    private void loadTabContentOnDemand(Tab slectedTab) {
        String tabId = slectedTab.getId();
        System.out.println("Switching to "+ tabId);
        switch (tabId){
            case "payloadTab":
                if (!payloadLoaded) {
                    loadViewIntoPane("fxml/payload-view.fxml", payloadPane);
                    payloadLoaded = true;
                }
                break;
            case "pkgTab":
                if (!pkgLoaded) {
                    loadViewIntoPane("fxml/pkg-view.fxml", pkgPane);
                    pkgLoaded = true;
                }
                break;
            case "settingsTab":
                if (!settingsLoaded) {
                    loadViewIntoPane("fxml/settings-view.fxml", settingsPane);
                    settingsLoaded = true;
                }
                break;
            case "aboutTab":
                if (!aboutLoaded) {
                    loadViewIntoPane("fxml/about-view.fxml", aboutPane);
                    aboutLoaded = true;
                }
                break;
            default:
                System.out.println("Failed to load tab" + tabId);
        }
    }


}