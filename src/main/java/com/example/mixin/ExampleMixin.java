package com.example.mixin;

import com.mojang.blaze3d.vulkan.VulkanDevice;
import net.minecraft.server.MinecraftServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(VulkanDevice.class)
public class ExampleMixin {
	@Shadow
	private boolean isIntegratedIntelMoltenVK;

	@Inject(at = @At("TAIL"), method = "<init>")
	private void init(CallbackInfo info) {
		isIntegratedIntelMoltenVK = false;
	}
}