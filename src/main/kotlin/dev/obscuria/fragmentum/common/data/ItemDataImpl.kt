package dev.obscuria.fragmentum.common.data

//? 1.20.1 {
import dev.obscuria.fragmentum.accessor.ItemAccessor
import net.minecraft.world.item.ItemStack
import org.jetbrains.annotations.ApiStatus

@ApiStatus.Internal
internal object ItemDataImpl {

	fun onItemStackInit(stack: ItemStack) {
		val item = stack.item as? ItemAccessor ?: return
		val defaultData = item.`fragmentum$defaultData`() ?: return
		defaultData.forEach { it.accept(stack) }
	}
}
//?}
