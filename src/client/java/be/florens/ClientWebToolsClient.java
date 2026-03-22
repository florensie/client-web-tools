package be.florens;

import io.javalin.Javalin;
import net.fabricmc.api.ClientModInitializer;

public class ClientWebToolsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Javalin.create(config ->
                        config.routes.post("/api/execute", new CommandExecutionHandler()))
                .start("127.0.0.1", 25580);
    }
}