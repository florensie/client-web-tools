package be.florens;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;

public class CommandExecutionHandler implements Handler {
    @Override
    public void handle(@NotNull Context ctx) {
        if (Minecraft.getInstance().player == null) {
            ctx.status(400).result("No player available yet.");
            return;
        }

        String command = ctx.body();
        Minecraft.getInstance().player.connection.sendCommand(command);
        ctx.status(200).result("Command executed: " + command);
    }
}
