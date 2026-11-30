package dev.obscuria.fragmentum.common.data

//? 1.20.1 {
import com.mojang.serialization.DynamicOps
import dev.obscuria.fragmentum.api.FragmentumContext
import dev.obscuria.fragmentum.api.common.data.DataContainer
import dev.obscuria.fragmentum.api.common.data.DataKey
import net.minecraft.nbt.CompoundTag
import net.minecraft.nbt.NbtOps
import net.minecraft.nbt.Tag
import net.minecraft.resources.RegistryOps
import net.minecraft.world.item.ItemStack

internal object ItemDataContainerImpl : DataContainer<ItemStack> {

	private const val TAG_NAME = "FragmentumData"

	override fun <V : Any> get(container: ItemStack, key: DataKey<V>): V? {
		return getTag(container)?.read(key)
	}

	override fun <V : Any> getOrDefault(container: ItemStack, key: DataKey<V>, defaultValue: V): V {
		return getTag(container)?.read(key) ?: defaultValue
	}

	override fun <V : Any> set(container: ItemStack, key: DataKey<V>, value: V) {
		val encoded = key.codec.encodeStart(ops(), value).result().orElse(null) ?: return
		getOrCreateTag(container).put(key.id.toString(), encoded)
	}

	override fun <V : Any> has(container: ItemStack, key: DataKey<V>): Boolean {
		return getTag(container)?.contains(key.id.toString()) ?: false
	}

	override fun <V : Any> remove(container: ItemStack, key: DataKey<V>): V? {
		val tag = getTag(container) ?: return null
		return tag.read(key).also {
			tag.remove(key.id.toString())
		}
	}

	private fun getTag(container: ItemStack): CompoundTag? {
		return container.tag?.get(TAG_NAME) as? CompoundTag
	}

	private fun getOrCreateTag(container: ItemStack): CompoundTag {
		val tag = container.orCreateTag
		return tag.getCompound(TAG_NAME).also {
			tag.put(TAG_NAME, it)
		}
	}

	private fun <V : Any> CompoundTag.read(key: DataKey<V>): V? {
		val tag = this.get(key.id.toString()) ?: return null
		return key.codec.parse(ops(), tag).result().orElse(null)
	}

	private fun ops(): DynamicOps<Tag> {
		return RegistryOps.create(NbtOps.INSTANCE, FragmentumContext.registryAccess())
	}
}
//?}
