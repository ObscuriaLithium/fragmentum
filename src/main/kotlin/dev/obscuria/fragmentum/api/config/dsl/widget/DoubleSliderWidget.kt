package dev.obscuria.fragmentum.api.config.dsl.widget

import dev.obscuria.fragmentum.api.config.Configurable
import dev.obscuria.fragmentum.api.config.format.DoubleFormatter
import dev.obscuria.fragmentum.api.config.format.DoubleFormatters

class DoubleSliderWidget(
	configurable: Configurable<Double>,
	var step: Double,
	var min: Double?,
	var max: Double?,
	var formatter: DoubleFormatter
) : ValueWidget<Double>(configurable) {

	var range: ClosedFloatingPointRange<Double>?
		get() = min?.let { lo -> max?.let { hi -> lo..hi } }
		set(value) {
			min = value?.start
			max = value?.endInclusive
		}
}

fun doubleSliderOption(
	configurable: Configurable<Double>,
	step: Double = 0.1,
	min: Double? = null,
	max: Double? = null,
	formatter: DoubleFormatter = DoubleFormatters.RAW,
	block: DoubleSliderWidget.() -> Unit = {}
): DoubleSliderWidget {
	return DoubleSliderWidget(configurable, step, min, max, formatter).apply(block)
}
