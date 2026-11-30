package dev.obscuria.fragmentum.api.config.dsl.widget

import dev.obscuria.fragmentum.api.config.Configurable

class CheckBoxWidget(
	configurable: Configurable<Boolean>
) : ValueWidget<Boolean>(configurable)

fun checkBoxOption(
	configurable: Configurable<Boolean>,
	block: CheckBoxWidget.() -> Unit = {}
): CheckBoxWidget {
	return CheckBoxWidget(configurable).apply(block)
}
