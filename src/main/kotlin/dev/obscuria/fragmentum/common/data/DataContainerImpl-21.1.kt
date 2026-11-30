package dev.obscuria.fragmentum.common.data

//? 1.21.1 {
/*import dev.obscuria.fragmentum.api.common.data.DataContainer
import dev.obscuria.fragmentum.api.common.data.DataKey
import net.minecraft.core.component.DataComponentType
import net.minecraft.world.item.ItemStack
import org.jetbrains.annotations.ApiStatus

@ApiStatus.Internal
internal object ItemDataContainerImpl : DataContainer<ItemStack> {

	override fun <V : Any> get(container: ItemStack, key: DataKey<V>): V? {
		return container.get(resolve(key))
	}

	override fun <V : Any> getOrDefault(container: ItemStack, key: DataKey<V>, defaultValue: V): V {
		return container.getOrDefault(resolve(key), defaultValue)
	}

	override fun <V : Any> set(container: ItemStack, key: DataKey<V>, value: V) {
		container.set(resolve(key), value)
	}

	override fun <V : Any> has(container: ItemStack, key: DataKey<V>): Boolean {
		return container.has(resolve(key))
	}

	override fun <V : Any> remove(container: ItemStack, key: DataKey<V>): V? {
		return container.remove(resolve(key))
	}

	private fun <V : Any> resolve(key: DataKey<V>): DataComponentType<V> {
		return (key as? DataKeyImpl<V>)?.component ?: error("Unsupported DataKey implementation: ${key::class}")
	}
}
*///?}
