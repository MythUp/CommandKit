package com.mythup.commandkit.mixin;

import com.mythup.commandkit.CommandCompletion;
import com.mythup.commandkit.mixin.accessor.CommandBoxAccessor;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.commands.SuggestionBox;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientCommonPacketListenerImpl.class)
public abstract class ClientPacketListenerMixin {
    @Shadow
    protected SuggestionBox commandSuggestions;

    @Inject(method = "handleCommands", at = @At("TAIL"))
    private void commandkit$registerAliases(CallbackInfo ci) {
        CommandCompletion.registerCommands(
                ((CommandBoxAccessor) (Object) commandSuggestions).commandkit$getDispatcher()
        );
    }
}
