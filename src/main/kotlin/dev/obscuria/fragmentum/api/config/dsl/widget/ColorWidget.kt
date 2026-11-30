package dev.obscuria.fragmentum.api.config.dsl.widget

import dev.obscuria.fragmentum.api.common.color.ARGB
import dev.obscuria.fragmentum.api.common.color.argbOf
import dev.obscuria.fragmentum.api.config.Configurable
import java.awt.Color

class ColorWidget(
	configurable: Configurable<Color>
) : ValueWidget<Color>(configurable) {

	var allowAlpha: Boolean = false
}

fun colorOption(
	configurable: Configurable<Color>,
	block: ColorWidget.() -> Unit = {}
): ColorWidget {
	return ColorWidget(configurable).apply(block)
}

fun colorArgbOption(
	configurable: Configurable<ARGB>,
	block: ColorWidget.() -> Unit = {}
): ColorWidget {
	return ColorWidget(ArgbColorConfigurable(configurable)).apply(block)
}

private class ArgbColorConfigurable(
	private val delegate: Configurable<ARGB>
) : Configurable<Color> {

	override val name: String get() = delegate.name
	override val default: Color get() = delegate.default.toColor()

	override fun get(): Color = delegate.get().toColor()
	override fun set(value: Color) = delegate.set(argbOf(value))
	override fun save() = delegate.save()
}
