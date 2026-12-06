package dev.obscuria.fragmentum.mixin;

//? forge || neoforge {
import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import dev.obscuria.fragmentum.FragmentumContextImpl;
import net.minecraft.server.MinecraftServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//? forge
@Mixin(value = net.minecraftforge.server.ServerLifecycleHooks.class, remap = false)
//? neoforge
//@Mixin(value = net.neoforged.neoforge.server.ServerLifecycleHooks.class, remap = false)
@MixinEnvironment(type = MixinEnvironment.Env.DEFAULT)
public abstract class MixinServerLifecycleHooks {

	@Inject(method = "handleServerAboutToStart", at = @At("HEAD"), remap = false)
	private static void handleServerAboutToStart$onHead(
			MinecraftServer server,
			/*? forge {*/ org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable<Boolean> cir /*?}*/
			/*? neoforge {*/ /*CallbackInfo ci *//*?}*/
	) {
		FragmentumContextImpl.INSTANCE.notifyServerStarting(server);
	}

	@Inject(method = "handleServerStopped", at = @At("HEAD"), remap = false)
	private static void handleServerStopped$onHead(
			MinecraftServer server, CallbackInfo ci
	) {
		FragmentumContextImpl.INSTANCE.notifyServerStopped(server);
	}
}
//?}
