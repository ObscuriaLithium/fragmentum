package dev.obscuria.fragmentum.api.config.dsl.widget

import dev.obscuria.fragmentum.api.config.Configurable
import net.minecraft.network.chat.Component

class BooleanToggleWidget(
	configurable: Configurable<Boolean>
) : ValueWidget<Boolean>(configurable) {

	var coloured: Boolean = false
	var formatter: ((Boolean) -> Component)? = null
}

fun booleanToggleOption(
	configurable: Configurable<Boolean>,
	block: BooleanToggleWidget.() -> Unit = {}
): BooleanToggleWidget {
	return BooleanToggleWidget(configurable).apply(block)
}
