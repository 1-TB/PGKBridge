package codes.vault.pgkbridge.models;

import com.google.gson.Gson;
import javafx.application.Platform;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.io.File;
import java.io.FileWriter;
import java.nio.file.Files;
import java.util.prefs.Preferences;

public class Config {
    private static final Preferences prefs = Preferences.userNodeForPackage(Config.class);
    private static Config instance;

    // Properties for binding
    private final StringProperty hostIP = new SimpleStringProperty();
    private final IntegerProperty hostBinPort = new SimpleIntegerProperty();
    private final IntegerProperty hostJarPort = new SimpleIntegerProperty();
    private final IntegerProperty hostPkgPort = new SimpleIntegerProperty();
    private final IntegerProperty localServerPort = new SimpleIntegerProperty();
    private final StringProperty pkgFolderPath = new SimpleStringProperty();

    private Config() {
        // Initialize properties with saved values
        hostIP.set(prefs.get("hostIP", "192.168.1.100"));
        hostBinPort.set(prefs.getInt("hostBinPort", 9020));
        hostJarPort.set(prefs.getInt("hostJarPort", 9025));
        hostPkgPort.set(prefs.getInt("hostPkgPort", 12800));
        localServerPort.set(prefs.getInt("localServerPort", 8080));
        pkgFolderPath.set(prefs.get("pkgFolderPath", System.getProperty("user.home") + "/PKG"));

        // Add listeners to save changes automatically
        hostIP.addListener((obs, oldVal, newVal) -> prefs.put("hostIP", newVal));
        hostBinPort.addListener((obs, oldVal, newVal) -> prefs.putInt("hostBinPort", newVal.intValue()));
        hostJarPort.addListener((obs, oldVal, newVal) -> prefs.putInt("hostJarPort", newVal.intValue()));
        hostPkgPort.addListener((obs, oldVal, newVal) -> prefs.putInt("hostPkgPort", newVal.intValue()));
        localServerPort.addListener((obs, oldVal, newVal) -> prefs.putInt("localServerPort", newVal.intValue()));
        pkgFolderPath.addListener((obs, oldVal, newVal) -> prefs.put("pkgFolderPath", newVal));
    }

    public static Config getInstance() {
        if (instance == null) {
            instance = new Config();
        }
        return instance;
    }

    // Property getters for binding
    public StringProperty hostIPProperty() { return hostIP; }
    public IntegerProperty hostBinPortProperty() { return hostBinPort; }
    public IntegerProperty hostJarPortProperty() { return hostJarPort; }
    public IntegerProperty hostPkgPortProperty() { return hostPkgPort; }
    public IntegerProperty localServerPortProperty() { return localServerPort; }
    public StringProperty pkgFolderPathProperty() { return pkgFolderPath; }

    // Traditional getters
    public String getHostIP() { return hostIP.get(); }
    public int getHostBinPort() { return hostBinPort.get(); }
    public int getHostJarPort() { return hostJarPort.get(); }
    public int getHostPkgPort() { return hostPkgPort.get(); }
    public int getLocalServerPort() { return localServerPort.get(); }
    public String getPkgFolderPath() { return pkgFolderPath.get(); }

    // Traditional setters
    public void setHostIP(String ip) { hostIP.set(ip); }
    public void setHostBinPort(int port) { hostBinPort.set(port); }
    public void setHostJarPort(int port) { hostJarPort.set(port); }
    public void setHostPkgPort(int port) { hostPkgPort.set(port); }
    public void setLocalServerPort(int port) { localServerPort.set(port); }
    public void setPkgFolderPath(String path) { pkgFolderPath.set(path); }

}


