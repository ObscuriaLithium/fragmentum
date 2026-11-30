package dev.obscuria.fragmentum.api.config.dsl

import dev.obscuria.fragmentum.config.dsl.ConfigBackends
import net.minecraft.client.gui.screens.Screen
import net.minecraft.network.chat.Component

fun buildConfigScreen(
	parent: Screen?,
	modId: String,
	block: ConfigScreenScope.() -> Unit
): Screen {
	return ConfigBackends.current.createScreen(ConfigScreenScope(modId).apply(block), parent)
}

@ConfigDsl
class ConfigScreenScope(val modId: String) {

	var title: Component? = null
	var keys: ConfigKeys = ConfigKeys.Default
	var onSave: (() -> Unit)? = null

	private val _categories = mutableListOf<CategoryEntry>()

	val categories: List<CategoryEntry> get() = _categories

	fun add(entry: CategoryEntry) {
		_categories += entry
	}

	operator fun CategoryEntry.unaryPlus() {
		add(this)
	}

	fun category(key: String, block: CategoryScope.() -> Unit) {
		add(CategoryScope(key).apply(block))
	}

	fun category(name: Component, block: CategoryScope.() -> Unit) {
		add(CategoryScope(null).apply { this.name = name }.apply(block))
	}
}
