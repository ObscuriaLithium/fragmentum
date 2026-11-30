package dev.obscuria.fragmentum.accessor;

//? 1.20.1 {
import dev.obscuria.fragmentum.api.common.data.DataKey;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Consumer;

public interface ItemPropertiesAccessor {

	<T> void fragmentum$data(DataKey<T> key, T value);

	@Nullable List<Consumer<ItemStack>> fragmentum$defaultData();
}
//?}
