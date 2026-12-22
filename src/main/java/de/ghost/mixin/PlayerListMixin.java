package de.ghost.mixin;

import de.ghost.GhostMod;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.PlayerList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerList.class)
public class PlayerListMixin {
    // Beim Verlassen (auch Server-Stopp) alles zurücksetzen, bevor gespeichert wird
    @Inject(method = "remove", at = @At("HEAD"))
    private void ghost$onLeave(ServerPlayer player, CallbackInfo ci) {
        GhostMod.disable(player);
    }
}
