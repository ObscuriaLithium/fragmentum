package dev.obscuria.fragmentum.api.config.dsl

import net.minecraft.network.chat.Component

fun CategoryContainer.group(key: String, block: GroupScope.() -> Unit = {}) {
	add(GroupScope(key).apply(block))
}

fun CategoryContainer.group(name: Component, block: GroupScope.() -> Unit = {}) {
	add(GroupScope(null).apply { this.name = name }.apply(block))
}

@ConfigDsl
class GroupScope(key: String?) : DescribedNode(key), OptionContainer, GroupEntry {

	var collapsed: Boolean = false

	private val _options = mutableListOf<OptionEntry>()

	val options: List<OptionEntry> get() = _options

	override fun add(entry: OptionEntry) {
		_options += entry
	}

	override fun translationKey(ctx: ConfigContext, key: String): String {
		return ctx.keys.group(ctx.modId, key)
	}
}
