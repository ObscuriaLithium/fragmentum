package dev.obscuria.fragmentum.common.data

//? 1.21.1 {
/*import com.mojang.serialization.Codec
import dev.obscuria.fragmentum.api.common.data.DataKey
import dev.obscuria.fragmentum.api.registry.Registrar
import net.minecraft.core.component.DataComponentType
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceLocation
import org.jetbrains.annotations.ApiStatus

@ApiStatus.Internal
internal class DataKeyImpl<T : Any>(
	val component: DataComponentType<T>,
	override val id: ResourceLocation,
	override val codec: Codec<T>
) : DataKey<T> {

	internal class Builder<T : Any>(
		val id: ResourceLocation,
		val codec: Codec<T>
	) : DataKey.Builder<T> {

		val builder: DataComponentType.Builder<T> = DataComponentType.builder<T>()

		override fun persistent(): DataKey.Builder<T> {
			builder.persistent(codec)
			return this
		}

		override fun cacheEncoding(): DataKey.Builder<T> {
			builder.cacheEncoding()
			return this
		}

		override fun register(registrar: Registrar): DataKey<T> {
			val type = builder.build()
			registrar.register(Registries.DATA_COMPONENT_TYPE, id) { type }
			return DataKeyImpl(type, id, codec)
		}
	}
}
*///?}
