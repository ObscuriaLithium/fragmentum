package dev.obscuria.fragmentum.platform.fabric;

//? fabric {
/*import dev.kikugie.fletching_table.annotation.fabric.Entrypoint;
import dev.obscuria.fragmentum.Fragmentum;import dev.obscuria.fragmentum.FragmentumClient;
import dev.obscuria.fragmentum.client.TooltipComponentRegistry;
import dev.obscuria.fragmentum.registry.AssetRegistryResourceManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.TooltipComponentCallback;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.ResourceManager;

@Entrypoint("client")
public class FabricClientEntrypoint implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		FragmentumClient.INSTANCE.onInitializeClient();
		TooltipComponentCallback.EVENT.register(TooltipComponentRegistry.INSTANCE::create);
		ResourceManagerHelper.get(PackType.CLIENT_RESOURCES).registerReloadListener(new ReloadListener());
	}

	private static class ReloadListener implements SimpleSynchronousResourceReloadListener {

		@Override
		public ResourceLocation getFabricId() {
			return Fragmentum.INSTANCE.id("listener");
		}

		@Override
		public void onResourceManagerReload(ResourceManager manager) {
			AssetRegistryResourceManager.INSTANCE.onResourceManagerReload(manager);
		}
	}
}
*///?}
