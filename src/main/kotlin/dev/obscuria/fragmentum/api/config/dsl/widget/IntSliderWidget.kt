package dev.obscuria.fragmentum.api.config.dsl.widget

import dev.obscuria.fragmentum.api.config.Configurable
import dev.obscuria.fragmentum.api.config.format.DoubleFormatter
import dev.obscuria.fragmentum.api.config.format.DoubleFormatters

class IntSliderWidget(
	configurable: Configurable<Int>,
	var step: Int,
	var min: Int?,
	var max: Int?,
	var formatter: DoubleFormatter
) : ValueWidget<Int>(configurable) {

	var range: IntRange?
		get() = min?.let { lo -> max?.let { hi -> lo..hi } }
		set(value) {
			min = value?.first
			max = value?.last
		}
}

fun intSliderOption(
	configurable: Configurable<Int>,
	step: Int = 1,
	min: Int? = null,
	max: Int? = null,
	formatter: DoubleFormatter = DoubleFormatters.RAW,
	block: IntSliderWidget.() -> Unit = {}
): IntSliderWidget {
	return IntSliderWidget(configurable, step, min, max, formatter).apply(block)
}
