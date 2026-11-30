package dev.obscuria.fragmentum.api.config.dsl

import net.minecraft.network.chat.Component

@ConfigDsl
class CategoryScope(
	var key: String?
) : CategoryContainer, CategoryEntry {

	var name: Component? = null
	var tooltip: Component? = null

	private val _options = mutableListOf<OptionEntry>()
	private val _groups = mutableListOf<GroupEntry>()

	val options: List<OptionEntry> get() = _options
	val groups: List<GroupEntry> get() = _groups

	override fun add(entry: OptionEntry) {
		_options += entry
	}

	override fun add(entry: GroupEntry) {
		_groups += entry
	}

	fun resolveName(ctx: ConfigContext): Component {
		return name ?: Component.translatable(
			ctx.keys.category(ctx.modId, key ?: error("Category has neither a name nor a key"))
		)
	}
}
