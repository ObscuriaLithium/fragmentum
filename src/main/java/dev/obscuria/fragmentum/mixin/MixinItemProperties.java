package dev.obscuria.fragmentum.mixin;

//? 1.20.1 {
import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import dev.obscuria.fragmentum.accessor.ItemPropertiesAccessor;
import dev.obscuria.fragmentum.api.common.data.DataContainer;
import dev.obscuria.fragmentum.api.common.data.DataKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.util.ArrayList;import java.util.List;
import java.util.function.Consumer;

@Mixin(Item.Properties.class)
@MixinEnvironment(type = MixinEnvironment.Env.DEFAULT)
public abstract class MixinItemProperties implements ItemPropertiesAccessor {

	@Unique private @Nullable List<Consumer<ItemStack>> fragmentum$defaultData = null;

	@Override
	public <T> void fragmentum$data(DataKey<T> key, T value) {
		if (fragmentum$defaultData == null) fragmentum$defaultData = new ArrayList<>();
		fragmentum$defaultData.add(stack -> DataContainer.Companion.setData(stack, key, value));
	}

	@Override
	public List<Consumer<ItemStack>> fragmentum$defaultData() {
		return fragmentum$defaultData;
	}
}
//?}
