package dev.obscuria.fragmentum.platform.forge;

//? forge {
import dev.obscuria.fragmentum.FragmentumClient;
import dev.obscuria.fragmentum.registry.AssetRegistryResourceManager;
import net.minecraftforge.client.event.RegisterClientReloadListenersEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

public final class ForgeClientEntrypoint {

	public static void init() {
		FragmentumClient.INSTANCE.onInitializeClient();
		var eventBus = FMLJavaModLoadingContext.get().getModEventBus();
		eventBus.addListener(ForgeClientEntrypoint::registerReloadListener);
	}

	private static void registerReloadListener(RegisterClientReloadListenersEvent event) {
		event.registerReloadListener(AssetRegistryResourceManager.INSTANCE);
	}
}
//?}
