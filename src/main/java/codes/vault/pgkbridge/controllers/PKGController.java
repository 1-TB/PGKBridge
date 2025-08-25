package codes.vault.pgkbridge.controllers;

import codes.vault.pgkbridge.models.Config;
import codes.vault.pgkbridge.services.RemotePacketInstaller;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.DirectoryChooser;
import javafx.stage.FileChooser;

import java.io.File;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class PKGController implements Initializable {
    @FXML public Button selectPkgFolderBtn;
    @FXML public Button selectPkgFilesBtn;
    @FXML public Button installPackagesBtn;
    @FXML public Button checkAppBtn;
    @FXML public Button uninstallGameBtn;
    @FXML public TextField pkgFolderPath;
    @FXML public TextField titleIdField;
    @FXML public TextField contentIdField;
    @FXML public TextField taskIdField;
    @FXML public ListView<String> pkgFilesList;
    @FXML public TextArea outputArea;
    @FXML public ProgressIndicator progressIndicator;
    @FXML public Button startTaskBtn;
    @FXML public Button stopTaskBtn;
    @FXML public Button pauseTaskBtn;
    @FXML public Button resumeTaskBtn;
    @FXML public Button getProgressBtn;

    private RemotePacketInstaller rpi;
    private Config config;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        rpi = new RemotePacketInstaller();
        config = Config.getInstance();
        
        pkgFolderPath.textProperty().bindBidirectional(config.pkgFolderPathProperty());
        progressIndicator.setVisible(false);

        selectPkgFolderBtn.setOnAction(e -> selectPkgFolder());
        selectPkgFilesBtn.setOnAction(e -> selectPkgFiles());
        installPackagesBtn.setOnAction(e -> installSelectedPackages());
        checkAppBtn.setOnAction(e -> checkApplication());
        uninstallGameBtn.setOnAction(e -> uninstallGame());
        startTaskBtn.setOnAction(e -> startTask());
        stopTaskBtn.setOnAction(e -> stopTask());
        pauseTaskBtn.setOnAction(e -> pauseTask());
        resumeTaskBtn.setOnAction(e -> resumeTask());
        getProgressBtn.setOnAction(e -> getTaskProgress());
    }

    private void selectPkgFolder() {
        DirectoryChooser directoryChooser = new DirectoryChooser();
        directoryChooser.setTitle("Select PKG Folder");
        
        if (!pkgFolderPath.getText().isEmpty()) {
            File currentDir = new File(pkgFolderPath.getText());
            if (currentDir.exists()) {
                directoryChooser.setInitialDirectory(currentDir);
            }
        }
        
        File selectedFolder = directoryChooser.showDialog(selectPkgFolderBtn.getScene().getWindow());
        if (selectedFolder != null) {
            pkgFolderPath.setText(selectedFolder.getAbsolutePath());
            loadPkgFilesFromFolder(selectedFolder);
        }
    }

    private void selectPkgFiles() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select PKG Files");
        fileChooser.getExtensionFilters().add(
            new FileChooser.ExtensionFilter("PKG Files", "*.pkg")
        );
        
        List<File> selectedFiles = fileChooser.showOpenMultipleDialog(selectPkgFilesBtn.getScene().getWindow());
        if (selectedFiles != null) {
            List<String> fileNames = selectedFiles.stream()
                .map(File::getName)
                .collect(Collectors.toList());
            pkgFilesList.getItems().setAll(fileNames);
        }
    }

    private void loadPkgFilesFromFolder(File folder) {
        try {
            List<String> pkgFiles = Files.walk(folder.toPath())
                .filter(Files::isRegularFile)
                .filter(path -> path.toString().toLowerCase().endsWith(".pkg"))
                .map(path -> path.getFileName().toString())
                .collect(Collectors.toList());
            
            pkgFilesList.getItems().setAll(pkgFiles);
        } catch (Exception e) {
            appendOutput("Error loading PKG files: " + e.getMessage());
        }
    }

    private void installSelectedPackages() {
        List<String> selectedFiles = pkgFilesList.getSelectionModel().getSelectedItems();
        if (selectedFiles.isEmpty()) {
            appendOutput("No PKG files selected for installation");
            return;
        }

        Task<Void> installTask = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                List<String> packageUrls = new ArrayList<>();
                String baseUrl = "http://" + config.getHostIP() + ":" + config.getLocalServerPort();
                
                for (String fileName : selectedFiles) {
                    packageUrls.add(baseUrl + "/" + fileName);
                }
                
                String response = rpi.installPackages(packageUrls);
                appendOutput("Install response: " + response);
                return null;
            }
        };

        installTask.setOnRunning(e -> {
            progressIndicator.setVisible(true);
            installPackagesBtn.setDisable(true);
        });

        installTask.setOnSucceeded(e -> {
            progressIndicator.setVisible(false);
            installPackagesBtn.setDisable(false);
        });

        installTask.setOnFailed(e -> {
            progressIndicator.setVisible(false);
            installPackagesBtn.setDisable(false);
            appendOutput("Installation failed: " + installTask.getException().getMessage());
        });

        new Thread(installTask).start();
    }

    private void checkApplication() {
        String titleId = titleIdField.getText().trim();
        if (titleId.isEmpty()) {
            appendOutput("Please enter a Title ID");
            return;
        }

        Task<Void> checkTask = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                String response = rpi.checkAppExists(titleId);
                appendOutput("App check response: " + response);
                return null;
            }
        };

        executeTask(checkTask, "Checking application...");
    }

    private void uninstallGame() {
        String titleId = titleIdField.getText().trim();
        if (titleId.isEmpty()) {
            appendOutput("Please enter a Title ID for uninstallation");
            return;
        }

        Task<Void> uninstallTask = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                String response = rpi.uninstallGame(titleId);
                appendOutput("Uninstall response: " + response);
                return null;
            }
        };

        executeTask(uninstallTask, "Uninstalling game...");
    }

    private void startTask() {
        String taskIdText = taskIdField.getText().trim();
        if (taskIdText.isEmpty()) {
            appendOutput("Please enter a Task ID");
            return;
        }

        try {
            int taskId = Integer.parseInt(taskIdText);
            Task<Void> startTaskTask = new Task<Void>() {
                @Override
                protected Void call() throws Exception {
                    String response = rpi.startTask(taskId);
                    appendOutput("Start task response: " + response);
                    return null;
                }
            };
            executeTask(startTaskTask, "Starting task...");
        } catch (NumberFormatException e) {
            appendOutput("Invalid Task ID format");
        }
    }

    private void stopTask() {
        String taskIdText = taskIdField.getText().trim();
        if (taskIdText.isEmpty()) {
            appendOutput("Please enter a Task ID");
            return;
        }

        try {
            int taskId = Integer.parseInt(taskIdText);
            Task<Void> stopTaskTask = new Task<Void>() {
                @Override
                protected Void call() throws Exception {
                    String response = rpi.stopTask(taskId);
                    appendOutput("Stop task response: " + response);
                    return null;
                }
            };
            executeTask(stopTaskTask, "Stopping task...");
        } catch (NumberFormatException e) {
            appendOutput("Invalid Task ID format");
        }
    }

    private void pauseTask() {
        String taskIdText = taskIdField.getText().trim();
        if (taskIdText.isEmpty()) {
            appendOutput("Please enter a Task ID");
            return;
        }

        try {
            int taskId = Integer.parseInt(taskIdText);
            Task<Void> pauseTaskTask = new Task<Void>() {
                @Override
                protected Void call() throws Exception {
                    String response = rpi.pauseTask(taskId);
                    appendOutput("Pause task response: " + response);
                    return null;
                }
            };
            executeTask(pauseTaskTask, "Pausing task...");
        } catch (NumberFormatException e) {
            appendOutput("Invalid Task ID format");
        }
    }

    private void resumeTask() {
        String taskIdText = taskIdField.getText().trim();
        if (taskIdText.isEmpty()) {
            appendOutput("Please enter a Task ID");
            return;
        }

        try {
            int taskId = Integer.parseInt(taskIdText);
            Task<Void> resumeTaskTask = new Task<Void>() {
                @Override
                protected Void call() throws Exception {
                    String response = rpi.resumeTask(taskId);
                    appendOutput("Resume task response: " + response);
                    return null;
                }
            };
            executeTask(resumeTaskTask, "Resuming task...");
        } catch (NumberFormatException e) {
            appendOutput("Invalid Task ID format");
        }
    }

    private void getTaskProgress() {
        String taskIdText = taskIdField.getText().trim();
        if (taskIdText.isEmpty()) {
            appendOutput("Please enter a Task ID");
            return;
        }

        try {
            int taskId = Integer.parseInt(taskIdText);
            Task<Void> progressTask = new Task<Void>() {
                @Override
                protected Void call() throws Exception {
                    String response = rpi.getTaskProgress(taskId);
                    appendOutput("Task progress: " + response);
                    return null;
                }
            };
            executeTask(progressTask, "Getting task progress...");
        } catch (NumberFormatException e) {
            appendOutput("Invalid Task ID format");
        }
    }

    private void executeTask(Task<Void> task, String message) {
        task.setOnRunning(e -> {
            progressIndicator.setVisible(true);
            appendOutput(message);
        });

        task.setOnSucceeded(e -> progressIndicator.setVisible(false));

        task.setOnFailed(e -> {
            progressIndicator.setVisible(false);
            appendOutput("Error: " + task.getException().getMessage());
        });

        new Thread(task).start();
    }

    private void appendOutput(String text) {
        javafx.application.Platform.runLater(() -> {
            outputArea.appendText(text + "\n");
            outputArea.setScrollTop(Double.MAX_VALUE);
        });
    }
}
