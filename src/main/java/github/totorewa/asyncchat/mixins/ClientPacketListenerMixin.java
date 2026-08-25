package github.totorewa.asyncchat.mixins;

import com.mojang.authlib.GameProfile;
import github.totorewa.asyncchat.AsyncChatMod;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.chat.ChatListener;
import net.minecraft.network.chat.ChatType;
import net.minecraft.network.chat.PlayerChatMessage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ClientPacketListener.class)
public class ClientPacketListenerMixin {
    @Redirect(
            method = "handlePlayerChat",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/multiplayer/chat/ChatListener;handlePlayerChatMessage(Lnet/minecraft/network/chat/PlayerChatMessage;Lcom/mojang/authlib/GameProfile;Lnet/minecraft/network/chat/ChatType$Bound;)V"
            ))
    private void dispatchMessage(ChatListener self, PlayerChatMessage playerChatMessage, GameProfile gameProfile, ChatType.Bound bound) {
        AsyncChatMod.getChatMessageDispatcher().handleMessage(self, playerChatMessage, gameProfile, bound);
    }
}
