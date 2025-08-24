package codes.vault.pgkbridge.models;

import com.google.gson.Gson;
import javafx.application.Platform;

import java.io.File;
import java.io.FileWriter;
import java.nio.file.Files;
import java.util.prefs.Preferences;

public class Config {
    private static final Preferences prefs = Preferences.userNodeForPackage(Config.class);

    //This way we dont need to worry about loading/saving files, just use the prefs API
    //Host IP and Ports

    public static String getHostIP(){
        return prefs.get("hostIP", "127.0.0.1");
    }
    public static void setHostIP(String ip){
        prefs.put("hostIP",ip);
    }
    public static int getHostBinPort(){
        return prefs.getInt("hostBinPort", 9025);
    }
    public static void setHostBinPort(int port){
        prefs.putInt("hostBinPort",port);
    }
    public static int getHostJarPort(){
        return prefs.getInt("hostJarPort", 9025);
    }
    public static void setHostJarPort(int port){
        prefs.putInt("hostJarPort",port);
    }
    public static int getHostPkgPort(){
        return prefs.getInt("hostPkgPort", 9025);
    }
    public static void setHostPkgPort(int port){
        prefs.putInt("hostPkgPort",port);
    }



}


