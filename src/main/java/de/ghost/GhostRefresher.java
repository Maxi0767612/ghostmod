package de.ghost;

import net.minecraft.server.level.ServerPlayer;
import java.util.List;

public interface GhostRefresher {
    void ghost$refresh(ServerPlayer target, List<ServerPlayer> viewers);
}
