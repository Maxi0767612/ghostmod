package de.ghost.mixin;

import de.ghost.TrackedBridge;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import java.util.List;

@Mixin(targets = "net.minecraft.server.level.ChunkMap$TrackedEntity")
public abstract class TrackedEntityMixin implements TrackedBridge {
    @Shadow public abstract void updatePlayer(ServerPlayer player);

    @Override
    public void ghost$update(List<ServerPlayer> viewers) {
        for (ServerPlayer viewer : viewers) updatePlayer(viewer);
    }
}
