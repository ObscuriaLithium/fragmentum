package dev.obscuria.fragmentum.api.config.dsl

import net.minecraft.ChatFormatting
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation

@ConfigDsl
abstract class DescribedNode(defaultKey: String?) {

	var key: String? = defaultKey
	var name: Component? = null
	var nameKey: String? = null
	var description: Component? = null
	var descriptionKey: String? = null
	var image: ResourceLocation? = null
	var reload: ReloadHint = ReloadHint.NONE

	private var descriptionEnabled = true
	private var staticImage: DescriptionModel.StaticImage? = null
	private val extraLines = mutableListOf<Component>()

	fun noDescription() {
		descriptionEnabled = false
	}

	fun appendDescription(vararg lines: Component) {
		extraLines += lines
	}

	fun staticImage(location: ResourceLocation, width: Int, height: Int) {
		staticImage = DescriptionModel.StaticImage(location, width, height)
	}

	fun resolveName(ctx: ConfigContext): Component {
		name?.let { return it }
		val baseKey = nameKey ?: key ?: error("Element has neither a name nor a key")
		return Component.translatable(translationKey(ctx, baseKey))
	}

	fun resolveDescription(ctx: ConfigContext): DescriptionModel? {
		if (!descriptionEnabled) return null

		var text: Component? = description
		if (text == null) {
			val baseKey = descriptionKey ?: key
			val fullKey = baseKey?.let { ctx.keys.description(translationKey(ctx, it)) }
			if (fullKey != null && ctx.hasTranslation(fullKey)) {
				text = Component.translatable(fullKey).withStyle(ChatFormatting.GRAY)
			}
		}

		val wrapperKey = reload.wrapperKey
		if (text != null && wrapperKey != null) {
			text = Component.translatable(wrapperKey, text)
		}

		val lines = listOfNotNull(text) + extraLines
		if (lines.isEmpty() && image == null && staticImage == null) return null
		return DescriptionModel(lines, image, staticImage)
	}

	protected abstract fun translationKey(ctx: ConfigContext, key: String): String
}
