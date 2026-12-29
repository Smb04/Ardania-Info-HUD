package de.ardania.hud.mixin;

import de.ardania.hud.ArdaniaSyncManager;
import net.minecraft.client.Minecraft;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.game.ServerboundChatCommandPacket;
import net.minecraft.network.protocol.game.ServerboundChatCommandSignedPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Faengt ausgehende Befehlspakete direkt auf Verbindungsebene ab.
 *
 * <p>Damit werden auch Befehle erkannt, die das Fabric-Command-Event umgehen
 * (z. B. LabyMod AutoText, Hotkeys, Chat-Overlays oder {@code sendUnattendedCommand}).</p>
 */
@Mixin(Connection.class)
public abstract class ConnectionMixin {

    @Shadow
    public abstract PacketFlow getSending();

    @Inject(method = "send(Lnet/minecraft/network/protocol/Packet;)V", at = @At("HEAD"))
    private void ardania$inspectOutgoingCommand(Packet<?> packet, CallbackInfo callbackInfo) {
        if (this.getSending() != PacketFlow.SERVERBOUND || packet == null) {
            return;
        }

        String command = null;
        if (packet instanceof ServerboundChatCommandPacket cmd) {
            command = cmd.command();
        } else if (packet instanceof ServerboundChatCommandSignedPacket signed) {
            command = signed.command();
        }

        if (command == null) {
            return;
        }

        try {
            Minecraft client = Minecraft.getInstance();
            ArdaniaSyncManager.getInstance().onOutgoingCommandPacket(command, client != null ? client.player : null);
        } catch (Throwable ignored) {
        }
    }
}
