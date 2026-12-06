package dev.obscuria.fragmentum.platform.fabric

//? fabric {
/*import dev.obscuria.fragmentum.api.registry.Deferred
import dev.obscuria.fragmentum.api.registry.Registrar
import net.minecraft.world.entity.EntityType
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.entity.ai.attributes.Attribute
import net.minecraft.world.entity.ai.attributes.AttributeSupplier
import org.jetbrains.annotations.ApiStatus
import java.util.Collections
import java.util.IdentityHashMap

typealias EntityTypePredicate = (EntityType<out LivingEntity>) -> Boolean
typealias AttributeModification = Registrar.AttributeModificationScope.() -> Unit

@ApiStatus.Internal
internal object FabricAttributeModification {

	private val MODIFICATIONS = mutableListOf<Pair<EntityTypePredicate, AttributeModification>>()
	private val PATCHED = IdentityHashMap<EntityType<*>, MutableSet<AttributeSupplier>>()

	fun addAttributes(predicate: EntityTypePredicate, block: AttributeModification) {
		MODIFICATIONS.add(predicate to block)
	}

	fun patch(entityType: EntityType<out LivingEntity>, supplier: AttributeSupplier) {
		val patched = PATCHED[entityType]
		if (patched?.contains(supplier) == true) return

		var matched = false
		for ((predicate, modification) in MODIFICATIONS) {
			if (!predicate.invoke(entityType)) continue
			Scope(supplier).apply {
				modification.invoke(this)
				finalizePatch()
			}
			matched = true
		}

		if (!matched) return
		PATCHED.getOrPut(entityType) {
			Collections.newSetFromMap(IdentityHashMap())
		}.add(supplier)
	}

	private class Scope(
		val supplier: AttributeSupplier,
		val builder: AttributeSupplier.Builder = AttributeSupplier.builder()
	) : Registrar.AttributeModificationScope {

		override fun add(attribute: Deferred<Attribute>) {
			//~ if 1.21.1 '.get()' -> '.holder()'
			builder.add(attribute.holder())
		}

		override fun add(attribute: Deferred<Attribute>, value: Double) {
			//~ if 1.21.1 '.get()' -> '.holder()'
			builder.add(attribute.holder(), value)
		}

		fun finalizePatch() {
			supplier.instances = buildMap {
				putAll(supplier.instances)
				putAll(builder.build().instances)
			}
		}
	}
}
*///?}
