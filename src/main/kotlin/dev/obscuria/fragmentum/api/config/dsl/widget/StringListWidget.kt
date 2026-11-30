package dev.obscuria.fragmentum.api.config.dsl.widget

import dev.obscuria.fragmentum.api.config.Configurable

class StringListWidget(
	configurable: Configurable<List<String>>
) : ListWidget<String>(configurable, "")

fun stringListOption(
	configurable: Configurable<List<String>>,
	block: StringListWidget.() -> Unit = {}
): StringListWidget {
	return StringListWidget(configurable).apply(block)
}
