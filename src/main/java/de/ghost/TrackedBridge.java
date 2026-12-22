package de.ghost;

import net.minecraft.server.level.ServerPlayer;
import java.util.List;

public interface TrackedBridge {
    void ghost$update(List<ServerPlayer> viewers);
}
