package de.ghost.mixin;

import de.ghost.GhostRefresher;
import de.ghost.TrackedBridge;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.server.level.ChunkMap;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import java.util.List;

@Mixin(ChunkMap.class)
public class ChunkMapMixin implements GhostRefresher {
    @Shadow @Final private Int2ObjectMap<?> entityMap;

    @Override
    public void ghost$refresh(ServerPlayer target, List<ServerPlayer> viewers) {
        Object tracked = entityMap.get(target.getId());
        if (tracked != null) ((TrackedBridge) tracked).ghost$update(viewers);
    }
}
