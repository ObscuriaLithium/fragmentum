package dev.obscuria.fragmentum.mixin;

//? 1.20.1 {
import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import dev.obscuria.fragmentum.accessor.ItemAccessor;
import dev.obscuria.fragmentum.accessor.ItemPropertiesAccessor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.function.Consumer;

@Mixin(Item.class)
@MixinEnvironment(type = MixinEnvironment.Env.DEFAULT)
public abstract class MixinItem implements ItemAccessor {

	@Unique private @Nullable List<Consumer<ItemStack>> fragmentum$defaultData = null;

	@Inject(method = "<init>", at = @At("TAIL"))
	private void init$onTail(Item.Properties properties, CallbackInfo ci) {
		this.fragmentum$defaultData = ((ItemPropertiesAccessor) properties).fragmentum$defaultData();
	}

	@Override
	public List<Consumer<ItemStack>> fragmentum$defaultData() {
		return fragmentum$defaultData;
	}
}
//?}
