package dev.obscuria.fragmentum.api.config.dsl.widget

import dev.obscuria.fragmentum.api.config.Configurable
import net.minecraft.network.chat.Component

class IntFieldWidget(
	configurable: Configurable<Int>,
	var min: Int?,
	var max: Int?
) : ValueWidget<Int>(configurable) {

	var formatter: ((Int) -> Component)? = null
}

fun intFieldOption(
	configurable: Configurable<Int>,
	min: Int? = null,
	max: Int? = null,
	block: IntFieldWidget.() -> Unit = {}
): IntFieldWidget {
	return IntFieldWidget(configurable, min, max).apply(block)
}
