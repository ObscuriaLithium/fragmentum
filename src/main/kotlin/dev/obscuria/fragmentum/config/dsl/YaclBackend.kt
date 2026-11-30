package dev.obscuria.fragmentum.config.dsl

import dev.isxander.yacl3.api.ConfigCategory
import dev.isxander.yacl3.api.OptionGroup
import dev.isxander.yacl3.api.YetAnotherConfigLib
import dev.obscuria.fragmentum.api.config.dsl.CategoryEntry
import dev.obscuria.fragmentum.api.config.dsl.CategoryScope
import dev.obscuria.fragmentum.api.config.dsl.ConfigContext
import dev.obscuria.fragmentum.api.config.dsl.ConfigScreenScope
import dev.obscuria.fragmentum.api.config.dsl.GroupEntry
import dev.obscuria.fragmentum.api.config.dsl.GroupScope
import net.minecraft.client.gui.screens.Screen
import net.minecraft.network.chat.Component
import org.jetbrains.annotations.ApiStatus

@ApiStatus.Internal
internal object YaclBackend : ConfigBackend {

	override fun createScreen(screen: ConfigScreenScope, parent: Screen?): Screen {
		val ctx = ConfigContext(screen.modId, screen.keys)
		val builder = YetAnotherConfigLib.createBuilder()
		builder.title(screen.title ?: Component.translatable(screen.keys.title(screen.modId)))
		screen.categories.forEach { builder.category(category(it, ctx)) }
		screen.onSave?.let { callback -> builder.save { callback() } }
		return builder.build().generateScreen(parent)
	}

	private fun category(entry: CategoryEntry, ctx: ConfigContext): ConfigCategory {
		val scope = entry as? CategoryScope ?: unsupported(entry)
		val builder = ConfigCategory.createBuilder()
		builder.name(scope.resolveName(ctx))
		scope.tooltip?.let { builder.tooltip(it) }
		scope.options.forEach { builder.option(YaclWidgets.option(it, ctx)) }
		scope.groups.forEach { builder.group(group(it, ctx)) }
		return builder.build()
	}

	private fun group(entry: GroupEntry, ctx: ConfigContext): OptionGroup {
		if (entry !is GroupScope) return YaclWidgets.list(entry, ctx)
		val builder = OptionGroup.createBuilder()
		builder.name(entry.resolveName(ctx))
		entry.resolveDescription(ctx)?.let { builder.description(YaclWidgets.description(it)) }
		builder.collapsed(entry.collapsed)
		entry.options.forEach { builder.option(YaclWidgets.option(it, ctx)) }
		return builder.build()
	}

	internal fun unsupported(entry: Any): Nothing {
		throw UnsupportedOperationException("The YACL backend cannot render ${entry::class.qualifiedName}")
	}
}
