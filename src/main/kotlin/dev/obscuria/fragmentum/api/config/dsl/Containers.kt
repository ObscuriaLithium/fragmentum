package dev.obscuria.fragmentum.api.config.dsl

@ConfigDsl
interface OptionContainer {

	fun add(entry: OptionEntry)

	operator fun OptionEntry.unaryPlus() {
		add(this)
	}
}

@ConfigDsl
interface CategoryContainer : OptionContainer {

	fun add(entry: GroupEntry)

	operator fun GroupEntry.unaryPlus() {
		add(this)
	}
}
