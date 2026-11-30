package dev.obscuria.fragmentum.api.common.data

import com.mojang.serialization.Codec
import dev.obscuria.fragmentum.api.registry.Registrar
import dev.obscuria.fragmentum.common.data.DataKeyImpl
import net.minecraft.resources.ResourceLocation

interface DataKey<T : Any> {
	val id: ResourceLocation
	val codec: Codec<T>

	interface Builder<T : Any> {

		fun persistent(): Builder<T>

		fun cacheEncoding(): Builder<T>

		fun register(registrar: Registrar): DataKey<T>
	}

	companion object {

		fun <T : Any> create(id: ResourceLocation, codec: Codec<T>): Builder<T> {
			return DataKeyImpl.Builder(id, codec)
		}
	}
}
