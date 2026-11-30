package dev.obscuria.fragmentum.api.config.dsl.widget

import dev.obscuria.fragmentum.api.config.Configurable
import dev.obscuria.fragmentum.api.config.dsl.ConfigContext
import dev.obscuria.fragmentum.api.config.dsl.ConfigFlag
import dev.obscuria.fragmentum.api.config.dsl.DescribedNode
import dev.obscuria.fragmentum.api.config.dsl.OptionEntry

abstract class ValueWidget<T : Any>(
	val configurable: Configurable<T>
) : DescribedNode(configurable.name), OptionEntry {

	var available: Boolean = true
	var instant: Boolean = false

	private val _flags = linkedSetOf<ConfigFlag>()

	val flags: Set<ConfigFlag> get() = _flags

	fun flag(vararg flag: ConfigFlag) {
		_flags += flag
	}

	override fun translationKey(ctx: ConfigContext, key: String): String {
		return ctx.keys.option(ctx.modId, key)
	}
}
