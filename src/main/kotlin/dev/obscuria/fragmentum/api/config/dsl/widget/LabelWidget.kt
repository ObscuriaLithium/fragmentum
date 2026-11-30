package dev.obscuria.fragmentum.api.config.dsl.widget

import dev.obscuria.fragmentum.api.config.dsl.ConfigContext
import dev.obscuria.fragmentum.api.config.dsl.OptionContainer
import dev.obscuria.fragmentum.api.config.dsl.OptionEntry
import net.minecraft.network.chat.Component

class LabelWidget(
	private val text: Component?,
	private val key: String?
) : OptionEntry {

	fun resolveText(ctx: ConfigContext): Component {
		return text ?: Component.translatable(ctx.keys.label(ctx.modId, checkNotNull(key)))
	}
}

fun OptionContainer.label(text: Component) {
	add(LabelWidget(text, null))
}

fun OptionContainer.label(key: String) {
	add(LabelWidget(null, key))
}
