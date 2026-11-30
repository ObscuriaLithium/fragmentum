package dev.obscuria.fragmentum.api.config.dsl.widget

import dev.obscuria.fragmentum.api.config.Configurable
import net.minecraft.network.chat.Component

class DoubleFieldWidget(
	configurable: Configurable<Double>,
	var min: Double?,
	var max: Double?
) : ValueWidget<Double>(configurable) {

	var formatter: ((Double) -> Component)? = null
}

fun doubleFieldOption(
	configurable: Configurable<Double>,
	min: Double? = null,
	max: Double? = null,
	block: DoubleFieldWidget.() -> Unit = {}
): DoubleFieldWidget {
	return DoubleFieldWidget(configurable, min, max).apply(block)
}
