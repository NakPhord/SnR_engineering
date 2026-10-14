package np_mods.snr_engineering.handler;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.MinecraftServer;

import java.util.ArrayList;
import java.util.List;

public class TickingTaskHandler {

    private static final List<TickingTask> activeTasks = new ArrayList<>();
    private static final List<TickingTask> tasksToAdd = new ArrayList<>();

    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(TickingTaskHandler::onTick);
    }

    public static void addTask(TickingTask task) {
        synchronized (tasksToAdd) {
            tasksToAdd.add(task);
        }
    }

    private static void onTick(MinecraftServer server) {
        synchronized (tasksToAdd) {
            if (!tasksToAdd.isEmpty()) {
                activeTasks.addAll(tasksToAdd);
                tasksToAdd.clear();
            }
        }

        activeTasks.removeIf(TickingTask::tick);
    }
}
