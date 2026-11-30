package dev.obscuria.fragmentum.api.config.dsl.widget

import dev.obscuria.fragmentum.api.config.Configurable

class DropdownStringWidget(
	configurable: Configurable<String>,
	var valuesProvider: () -> List<String>
) : ValueWidget<String>(configurable) {

	var allowAnyValue: Boolean = false
	var allowEmptyValue: Boolean = false

	fun values(vararg values: String) {
		valuesProvider = { values.toList() }
	}

	fun values(values: List<String>) {
		valuesProvider = { values }
	}
}

fun dropdownStringOption(
	configurable: Configurable<String>,
	values: () -> List<String> = { emptyList() },
	block: DropdownStringWidget.() -> Unit = {}
): DropdownStringWidget {
	return DropdownStringWidget(configurable, values).apply(block)
}
