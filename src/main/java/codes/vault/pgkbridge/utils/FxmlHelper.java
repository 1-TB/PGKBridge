package codes.vault.pgkbridge.utils;

import codes.vault.pgkbridge.Main;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.TextFormatter;
import javafx.scene.layout.AnchorPane;
import javafx.util.converter.IntegerStringConverter;

public class FxmlHelper {
    public static void loadViewIntoPane(String fxmlPath, AnchorPane tagetPane){
        try{
            FXMLLoader loader = new FXMLLoader(Main.class.getResource(fxmlPath));
            Node content = loader.load();

            //Fill the entire pane
            AnchorPane.setTopAnchor(content, 0.0);
            AnchorPane.setBottomAnchor(content, 0.0);
            AnchorPane.setLeftAnchor(content, 0.0);
            AnchorPane.setRightAnchor(content, 0.0);

            tagetPane.getChildren().add(content);

        } catch (Exception e){
            System.err.println("Failed to load FXML at "+ Main.class.getResource(fxmlPath));
            System.err.println(e.getMessage());
        }

    }

}
