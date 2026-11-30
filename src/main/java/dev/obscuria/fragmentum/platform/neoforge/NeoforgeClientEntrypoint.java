package dev.obscuria.fragmentum.platform.neoforge;

//? neoforge {
/*import dev.obscuria.fragmentum.Fragmentum;
import dev.obscuria.fragmentum.FragmentumClient;
import dev.obscuria.fragmentum.registry.AssetRegistryResourceManager;
import net.neoforged.neoforge.client.event.RegisterClientReloadListenersEvent;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(value = Fragmentum.MOD_ID, dist = Dist.CLIENT)
public class NeoforgeClientEntrypoint {

	public NeoforgeClientEntrypoint(IEventBus eventBus) {
		FragmentumClient.INSTANCE.onInitializeClient();
		eventBus.addListener(NeoforgeClientEntrypoint::registerReloadListener);
	}

	private static void registerReloadListener(RegisterClientReloadListenersEvent event) {
		event.registerReloadListener(AssetRegistryResourceManager.INSTANCE);
	}
}
*///?}
