package dev.obscuria.fragmentum.api.config.dsl.widget

import dev.obscuria.fragmentum.api.config.Configurable
import dev.obscuria.fragmentum.api.config.dsl.ConfigContext
import dev.obscuria.fragmentum.api.config.dsl.ConfigFlag
import dev.obscuria.fragmentum.api.config.dsl.DescribedNode
import dev.obscuria.fragmentum.api.config.dsl.GroupEntry

abstract class ListWidget<T : Any>(
	val configurable: Configurable<List<T>>,
	var initial: T
) : DescribedNode(configurable.name), GroupEntry {

	var available: Boolean = true
	var collapsed: Boolean? = null
	var minEntries: Int? = null
	var maxEntries: Int? = null
	var insertAtEnd: Boolean? = null

	private val _flags = linkedSetOf<ConfigFlag>()

	val flags: Set<ConfigFlag> get() = _flags

	fun flag(vararg flag: ConfigFlag) {
		_flags += flag
	}

	override fun translationKey(ctx: ConfigContext, key: String): String {
		return ctx.keys.option(ctx.modId, key)
	}
}
