package de.kleinerich;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

public class KleinerIch implements ClientModInitializer {
	/** 0.85 = 15 % kleiner. Hier aendern, wenn du eine andere Groesse willst. */
	public static final float GROESSE = 0.85F;

	public static boolean aktiv = false;

	@Override
	public void onInitializeClient() {
		KeyMapping.Category kategorie = KeyMapping.Category.register(
				Identifier.fromNamespaceAndPath("kleinerich", "main"));

		KeyMapping taste = KeyMappingHelper.registerKeyMapping(
				new KeyMapping("key.kleinerich.toggle", InputConstants.KEY_G, kategorie));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (taste.consumeClick()) {
				aktiv = !aktiv;
			}
		});
	}
}
