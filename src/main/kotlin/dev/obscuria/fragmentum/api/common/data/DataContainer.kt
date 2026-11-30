package dev.obscuria.fragmentum.api.common.data

import dev.obscuria.fragmentum.common.data.ItemDataContainerImpl
import net.minecraft.world.item.ItemStack

interface DataContainer<T : Any> {

	fun <V : Any> get(container: T, key: DataKey<V>): V?

	fun <V : Any> getOrDefault(container: T, key: DataKey<V>, defaultValue: V): V

	fun <V : Any> set(container: T, key: DataKey<V>, value: V)

	fun <V : Any> has(container: T, key: DataKey<V>): Boolean

	fun <V : Any> remove(container: T, key: DataKey<V>): V?

	companion object {

		val ITEM: DataContainer<ItemStack> = ItemDataContainerImpl

		fun <V : Any> ItemStack.getData(key: DataKey<V>): V? {
			return ITEM.get(this, key)
		}

		fun <V : Any> ItemStack.getDataOrDefault(key: DataKey<V>, defaultValue: V): V {
			return ITEM.getOrDefault(this, key, defaultValue)
		}

		fun <V : Any> ItemStack.setData(key: DataKey<V>, value: V) {
			return ITEM.set(this, key, value)
		}

		fun <V : Any> ItemStack.hasData(key: DataKey<V>): Boolean {
			return ITEM.has(this, key)
		}

		fun <V : Any> ItemStack.removeData(key: DataKey<V>): V? {
			return ITEM.remove(this, key)
		}
	}
}
