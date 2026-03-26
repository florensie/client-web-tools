package be.florens;

import io.javalin.Javalin;
import io.javalin.http.staticfiles.Location;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ClientWebToolsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Path configPath = FabricLoader.getInstance().getConfigDir().resolve("client-web-tools");
        Path staticPath = configPath.resolve("static");
        try {
            Files.createDirectories(staticPath);
        } catch (IOException e) {
            throw new RuntimeException("Could not create directory for static resources", e);
        }

        Javalin.create(config -> {
                    config.staticFiles.add(staticPath.toString(), Location.EXTERNAL);
                    config.routes.post("/api/execute", new CommandExecutionHandler());
                })
                .start("127.0.0.1", 25580);
    }
}
