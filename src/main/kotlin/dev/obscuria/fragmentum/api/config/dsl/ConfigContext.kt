package dev.obscuria.fragmentum.api.config.dsl

import net.minecraft.locale.Language

class ConfigContext(
	val modId: String,
	val keys: ConfigKeys
) {

	fun hasTranslation(key: String): Boolean {
		return Language.getInstance().has(key)
	}
}
