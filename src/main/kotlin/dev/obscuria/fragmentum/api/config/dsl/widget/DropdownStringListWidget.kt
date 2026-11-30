package dev.obscuria.fragmentum.api.config.dsl.widget

import dev.obscuria.fragmentum.api.config.Configurable

class DropdownStringListWidget(
	configurable: Configurable<List<String>>,
	var valuesProvider: () -> List<String>
) : ListWidget<String>(configurable, "") {

	var allowAnyValue: Boolean = false
	var allowEmptyValue: Boolean = false

	fun values(vararg values: String) {
		valuesProvider = { values.toList() }
	}

	fun values(values: List<String>) {
		valuesProvider = { values }
	}
}

fun dropdownStringListOption(
	configurable: Configurable<List<String>>,
	values: () -> List<String> = { emptyList() },
	block: DropdownStringListWidget.() -> Unit = {}
): DropdownStringListWidget {
	return DropdownStringListWidget(configurable, values).apply(block)
}
