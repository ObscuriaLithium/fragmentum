package dev.obscuria.fragmentum.api.config.dsl

interface ConfigKeys {

	fun title(modId: String): String = "config.$modId.title"

	fun category(modId: String, key: String): String = "config.$modId.category.$key"

	fun group(modId: String, key: String): String = "config.$modId.group.$key"

	fun option(modId: String, key: String): String = "config.$modId.option.$key"

	fun label(modId: String, key: String): String = "config.$modId.label.$key"

	fun description(translationKey: String): String = "$translationKey.desc"

	companion object Default : ConfigKeys
}
