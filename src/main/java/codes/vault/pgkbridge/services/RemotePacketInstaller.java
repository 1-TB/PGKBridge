package codes.vault.pgkbridge.services;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import codes.vault.pgkbridge.models.Config;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;

public class RemotePacketInstaller {
    private final HttpClient httpClient;
    private final Gson gson;
    private final Config config;

    public RemotePacketInstaller() {
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();
        this.gson = new Gson();
        this.config = Config.getInstance();
    }

    public String installPackages(List<String> packageUrls) throws IOException, InterruptedException {
        JsonObject requestBody = new JsonObject();
        requestBody.addProperty("type", "direct");
        requestBody.add("packages", gson.toJsonTree(packageUrls));

        return sendPostRequest("/api/install", requestBody);
    }

    public String installFromCDN(String cdnUrl) throws IOException, InterruptedException {
        JsonObject requestBody = new JsonObject();
        requestBody.addProperty("type", "ref_pkg_url");
        requestBody.addProperty("url", cdnUrl);

        return sendPostRequest("/api/install", requestBody);
    }

    public String checkAppExists(String titleId) throws IOException, InterruptedException {
        JsonObject requestBody = new JsonObject();
        requestBody.addProperty("title_id", titleId);

        return sendPostRequest("/api/is_exists", requestBody);
    }

    public String startTask(int taskId) throws IOException, InterruptedException {
        JsonObject requestBody = new JsonObject();
        requestBody.addProperty("task_id", taskId);

        return sendPostRequest("/api/start_task", requestBody);
    }

    public String stopTask(int taskId) throws IOException, InterruptedException {
        JsonObject requestBody = new JsonObject();
        requestBody.addProperty("task_id", taskId);

        return sendPostRequest("/api/stop_task", requestBody);
    }

    public String pauseTask(int taskId) throws IOException, InterruptedException {
        JsonObject requestBody = new JsonObject();
        requestBody.addProperty("task_id", taskId);

        return sendPostRequest("/api/pause_task", requestBody);
    }

    public String resumeTask(int taskId) throws IOException, InterruptedException {
        JsonObject requestBody = new JsonObject();
        requestBody.addProperty("task_id", taskId);

        return sendPostRequest("/api/resume_task", requestBody);
    }

    public String unregisterTask(int taskId) throws IOException, InterruptedException {
        JsonObject requestBody = new JsonObject();
        requestBody.addProperty("task_id", taskId);

        return sendPostRequest("/api/unregister_task", requestBody);
    }

    public String getTaskProgress(int taskId) throws IOException, InterruptedException {
        JsonObject requestBody = new JsonObject();
        requestBody.addProperty("task_id", taskId);

        return sendPostRequest("/api/get_task_progress", requestBody);
    }

    public String findTask(String contentId, int subType) throws IOException, InterruptedException {
        JsonObject requestBody = new JsonObject();
        requestBody.addProperty("content_id", contentId);
        requestBody.addProperty("sub_type", subType);

        return sendPostRequest("/api/find_task", requestBody);
    }

    public String uninstallGame(String titleId) throws IOException, InterruptedException {
        JsonObject requestBody = new JsonObject();
        requestBody.addProperty("title_id", titleId);

        return sendPostRequest("/api/uninstall_game", requestBody);
    }

    public String uninstallPatch(String titleId) throws IOException, InterruptedException {
        JsonObject requestBody = new JsonObject();
        requestBody.addProperty("title_id", titleId);

        return sendPostRequest("/api/uninstall_patch", requestBody);
    }

    public String uninstallAdditionalContent(String contentId) throws IOException, InterruptedException {
        JsonObject requestBody = new JsonObject();
        requestBody.addProperty("content_id", contentId);

        return sendPostRequest("/api/uninstall_ac", requestBody);
    }

    public String uninstallTheme(String contentId) throws IOException, InterruptedException {
        JsonObject requestBody = new JsonObject();
        requestBody.addProperty("content_id", contentId);

        return sendPostRequest("/api/uninstall_theme", requestBody);
    }

    private String sendPostRequest(String endpoint, JsonObject requestBody) throws IOException, InterruptedException {
        String url = "http://" + config.getHostIP() + ":12800" + endpoint;
        
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(gson.toJson(requestBody)))
                .timeout(Duration.ofSeconds(30))
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }
}