package dev.obscuria.fragmentum.common.data

//? 1.20.1 {
import com.mojang.serialization.Codec
import dev.obscuria.fragmentum.api.common.data.DataKey
import dev.obscuria.fragmentum.api.registry.Registrar
import net.minecraft.resources.ResourceLocation

internal class DataKeyImpl<T : Any>(
	override val id: ResourceLocation,
	override val codec: Codec<T>
) : DataKey<T> {

	internal class Builder<T : Any>(
		val id: ResourceLocation,
		val codec: Codec<T>
	) : DataKey.Builder<T> {

		override fun persistent(): DataKey.Builder<T> = this

		override fun cacheEncoding(): DataKey.Builder<T> = this

		override fun register(registrar: Registrar): DataKey<T> {
			return DataKeyImpl(id, codec)
		}
	}
}
//?}
