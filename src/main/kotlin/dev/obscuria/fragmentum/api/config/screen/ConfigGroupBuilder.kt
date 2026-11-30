package dev.obscuria.fragmentum.api.config.screen

import net.minecraft.network.chat.Component

interface ConfigGroupBuilder {

	fun label(component: Component): ConfigGroupBuilder

	fun option(builder: OptionBuilder<*, *>): ConfigGroupBuilder
}
