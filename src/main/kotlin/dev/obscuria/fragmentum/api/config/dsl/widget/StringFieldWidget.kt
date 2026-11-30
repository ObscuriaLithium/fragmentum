package dev.obscuria.fragmentum.api.config.dsl.widget

import dev.obscuria.fragmentum.api.config.Configurable

class StringFieldWidget(
	configurable: Configurable<String>
) : ValueWidget<String>(configurable)

fun stringFieldOption(
	configurable: Configurable<String>,
	block: StringFieldWidget.() -> Unit = {}
): StringFieldWidget {
	return StringFieldWidget(configurable).apply(block)
}
