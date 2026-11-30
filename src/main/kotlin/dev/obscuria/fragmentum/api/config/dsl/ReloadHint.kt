package dev.obscuria.fragmentum.api.config.dsl

enum class ReloadHint(val wrapperKey: String?) {
	NONE(null),
	ANY("config.fragmentum.anyReloadWrapper"),
	WORLD("config.fragmentum.worldReloadWrapper")
}
