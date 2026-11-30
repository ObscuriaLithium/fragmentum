package dev.obscuria.fragmentum.api.config.dsl.widget

import dev.obscuria.fragmentum.api.config.Configurable
import net.minecraft.network.chat.Component

class EnumCycleWidget<E : Enum<E>>(
	configurable: Configurable<E>,
	val enumClass: Class<E>
) : ValueWidget<E>(configurable) {

	var formatter: ((E) -> Component)? = null
}

fun <E : Enum<E>> enumCycleOption(
	configurable: Configurable<E>,
	enumClass: Class<E>,
	block: EnumCycleWidget<E>.() -> Unit = {}
): EnumCycleWidget<E> {
	return EnumCycleWidget(configurable, enumClass).apply(block)
}

inline fun <reified E : Enum<E>> enumCycleOption(
	configurable: Configurable<E>,
	noinline block: EnumCycleWidget<E>.() -> Unit = {}
): EnumCycleWidget<E> {
	return enumCycleOption(configurable, E::class.java, block)
}
