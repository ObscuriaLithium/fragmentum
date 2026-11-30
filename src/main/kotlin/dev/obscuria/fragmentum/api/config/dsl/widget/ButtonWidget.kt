package dev.obscuria.fragmentum.api.config.dsl.widget

import dev.obscuria.fragmentum.api.config.dsl.ConfigContext
import dev.obscuria.fragmentum.api.config.dsl.DescribedNode
import dev.obscuria.fragmentum.api.config.dsl.OptionEntry
import net.minecraft.client.gui.screens.Screen
import net.minecraft.network.chat.Component

class ButtonWidget(key: String) : DescribedNode(key), OptionEntry {

	var text: Component? = null
	var available: Boolean = true

	private var clickHandler: (Screen) -> Unit = {}

	fun action(handler: (Screen) -> Unit) {
		clickHandler = handler
	}

	fun click(screen: Screen) {
		clickHandler(screen)
	}

	override fun translationKey(ctx: ConfigContext, key: String): String {
		return ctx.keys.option(ctx.modId, key)
	}
}

fun buttonOption(
	key: String,
	block: ButtonWidget.() -> Unit = {}
): ButtonWidget {
	return ButtonWidget(key).apply(block)
}
