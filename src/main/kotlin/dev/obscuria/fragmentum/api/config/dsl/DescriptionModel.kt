package dev.obscuria.fragmentum.api.config.dsl

import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation

class DescriptionModel(
	val lines: List<Component>,
	val webpImage: ResourceLocation?,
	val staticImage: StaticImage?
) {
	class StaticImage(
		val location: ResourceLocation,
		val width: Int,
		val height: Int
	)
}
