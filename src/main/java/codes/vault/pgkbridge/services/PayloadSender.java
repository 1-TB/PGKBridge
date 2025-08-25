package codes.vault.pgkbridge.services;

import codes.vault.pgkbridge.Main;
import codes.vault.pgkbridge.models.Config;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Paths;

public class PayloadSender {
    private static void sendPayload(String filePath, String host, int port){
        try {
            //Load our payload as bytes
            byte[] data = Files.readAllBytes(Paths.get(filePath));
            //Create and send payload
            Socket sock = new Socket(host,port);
            OutputStream out = sock.getOutputStream();
            out.write(data);
            out.flush();

            //close socket
            out.close();

            System.out.println("Successfully sent payload located at "+filePath+" to "+host+":"+port+". Total bytes: "+data.length);

        }catch (IOException e){
            System.err.println("Error sending JAR: " + e.getMessage());
        }
    }
    public static void sendLapse(){
        sendPayload(Main.class.getResource("payloads/Lapse1.2.jar").getPath(), Config.getInstance().getHostIP(), Config.getInstance().getHostJarPort());

    }
    public static void sendHen(){
        sendPayload(Main.class.getResource("payloads/goldhen.bin").getPath(), Config.getInstance().getHostIP(), Config.getInstance().getHostBinPort());
    }
    public static void sendCustom(String filePath){
        if(filePath.endsWith(".jar")){
            sendPayload(filePath, Config.getInstance().getHostIP(), Config.getInstance().getHostJarPort());
        }else{
            sendPayload(filePath, Config.getInstance().getHostIP(), Config.getInstance().getHostBinPort());
        }
    }
}
