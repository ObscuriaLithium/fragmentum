package dev.obscuria.fragmentum.config.dsl

import dev.obscuria.fragmentum.api.config.dsl.ConfigScreenScope
import net.minecraft.client.gui.screens.Screen
import org.jetbrains.annotations.ApiStatus

@ApiStatus.Internal
internal interface ConfigBackend {

	fun createScreen(screen: ConfigScreenScope, parent: Screen?): Screen
}
