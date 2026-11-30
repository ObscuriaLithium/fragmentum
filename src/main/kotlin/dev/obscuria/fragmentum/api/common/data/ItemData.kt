package dev.obscuria.fragmentum.api.common.data

import net.minecraft.world.item.Item

fun <T : Any> Item.Properties.data(key: DataKey<T>, value: T): Item.Properties {
	//? 1.20.1
	(this as dev.obscuria.fragmentum.accessor.ItemPropertiesAccessor).`fragmentum$data`(key, value)
	//? 1.21.1
	//(key as dev.obscuria.fragmentum.common.data.DataKeyImpl<T>).let { this.component(it.component, value) }
	return this
}
