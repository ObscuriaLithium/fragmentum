package dev.obscuria.fragmentum.config.dsl

import org.jetbrains.annotations.ApiStatus

@ApiStatus.Internal
internal object ConfigBackends {

	var current: ConfigBackend = YaclBackend
}
