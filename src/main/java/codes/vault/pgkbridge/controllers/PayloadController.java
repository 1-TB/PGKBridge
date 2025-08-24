package codes.vault.pgkbridge.controllers;

import codes.vault.pgkbridge.services.PayloadSender;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.File;
import java.net.URL;
import java.util.ResourceBundle;

public class PayloadController implements Initializable {
    //FXML
    @FXML Button lapseBtn;
    @FXML Button henBtn;
    @FXML Button sendBtn;
    @FXML TextField filePath;

    @Override
    public void initialize(URL location, ResourceBundle resources){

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




}
