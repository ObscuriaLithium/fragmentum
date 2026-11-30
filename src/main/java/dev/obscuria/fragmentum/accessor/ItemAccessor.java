package dev.obscuria.fragmentum.accessor;

//? 1.20.1 {
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Consumer;

public interface ItemAccessor {

	@Nullable List<Consumer<ItemStack>> fragmentum$defaultData();
}
//?}
