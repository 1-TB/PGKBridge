package codes.vault.pgkbridge.controllers;

import codes.vault.pgkbridge.services.PayloadSender;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;

import java.io.File;
import java.net.URL;
import java.util.ResourceBundle;

public class PayloadController implements Initializable {
    //FXML
    @FXML Button lapseBtn;
    @FXML Button henBtn;
    @FXML Button sendBtn;
    @FXML Button browseBtn;
    @FXML TextField filePath;

    @Override
    public void initialize(URL location, ResourceBundle resources){
        browseBtn.setOnAction(e -> browseForFile());
    }

    @FXML
    private void sendLapse(){
        System.out.println("Sending lapse payload!");
        PayloadSender.sendLapse();
    }

    @FXML
    private void sendHen(){
        System.out.println("Sending Hen payload!");
        PayloadSender.sendHen();
    }

    @FXML
    private void sendCustom(){
        String filePathStr = filePath.getText();
        boolean validFile = false;
        File file = new File(filePathStr);
        validFile = file.exists();
        if(validFile) {
            System.out.println("Sending custom payload: " + file.getName());
            PayloadSender.sendCustom(filePathStr);
        }else {
            System.out.println("Please enter a valid system file, cannot find the specified file!");
        }

    }

    private void browseForFile() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Payload File");
        fileChooser.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter("Binary Files", "*.bin"),
            new FileChooser.ExtensionFilter("JAR Files", "*.jar"),
            new FileChooser.ExtensionFilter("All Files", "*.*")
        );
        
        File selectedFile = fileChooser.showOpenDialog(browseBtn.getScene().getWindow());
        if (selectedFile != null) {
            filePath.setText(selectedFile.getAbsolutePath());
        }
    }

}
