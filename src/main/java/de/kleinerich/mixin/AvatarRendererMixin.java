package de.kleinerich.mixin;

import de.kleinerich.KleinerIch;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.Avatar;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AvatarRenderer.class)
public class AvatarRendererMixin {
	// Aendert nur das Aussehen beim Zeichnen. Hitbox und Serverdaten bleiben gleich.
	@Inject(
			method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V",
			at = @At("TAIL"))
	private void kleinerich$verkleinern(Avatar avatar, AvatarRenderState state, float partialTick, CallbackInfo ci) {
		if (KleinerIch.aktiv && avatar == Minecraft.getInstance().player) {
			state.scale *= KleinerIch.GROESSE;
		}
	}
}
