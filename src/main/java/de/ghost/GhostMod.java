package de.ghost;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.GameType;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class GhostMod implements ModInitializer {
    /** Ghost-Spieler -> Spielmodus vor dem Einschalten */
    private static final Map<UUID, GameType> GHOSTS = new HashMap<>();

    public static boolean isGhost(ServerPlayer p) {
        return GHOSTS.containsKey(p.getUUID());
    }

    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, access, env) ->
            dispatcher.register(Commands.literal("ghost")
                .requires(Commands.hasPermission(new net.minecraft.server.permissions.PermissionCheck.Require(net.minecraft.server.permissions.Permissions.COMMANDS_GAMEMASTER)))
                .executes(ctx -> {
                    ServerPlayer p = ctx.getSource().getPlayerOrException();
                    boolean on = !isGhost(p);
                    if (on) enable(p); else disable(p);
                    p.sendSystemMessage(Component.literal(on ? "Ghost-Modus AN" : "Ghost-Modus AUS"));
                    return 1;
                })));
    }

    public static void enable(ServerPlayer p) {
        GHOSTS.put(p.getUUID(), p.gameMode.getGameModeForPlayer());
        p.setGameMode(GameType.SURVIVAL);
        p.getAbilities().mayfly = true;
        p.getAbilities().flying = true;
        p.getAbilities().invulnerable = true;
        p.onUpdateAbilities();
        p.setSilent(true);
        p.blocksBuilding = false;
        refresh(p);
    }

    public static void disable(ServerPlayer p) {
        GameType old = GHOSTS.remove(p.getUUID());
        if (old == null) return;
        p.setSilent(false);
        p.blocksBuilding = true;
        // erst Survival-Werte zurücksetzen, dann den alten Modus wiederherstellen
        p.getAbilities().mayfly = false;
        p.getAbilities().flying = false;
        p.getAbilities().invulnerable = false;
        p.setGameMode(old);
        old.updatePlayerAbilities(p.getAbilities());
        p.onUpdateAbilities();
        refresh(p);
    }

    private static void refresh(ServerPlayer p) {
        ServerLevel level = (ServerLevel) p.level();
        ((GhostRefresher) level.getChunkSource().chunkMap).ghost$refresh(p, level.players());
    }
}
