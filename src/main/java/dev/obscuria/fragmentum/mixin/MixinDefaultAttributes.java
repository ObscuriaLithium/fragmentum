package dev.obscuria.fragmentum.mixin;

//? fabric {
/*import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import dev.obscuria.fragmentum.platform.fabric.FabricAttributeModification;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.DefaultAttributes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(DefaultAttributes.class)
@MixinEnvironment(type = MixinEnvironment.Env.DEFAULT)
public abstract class MixinDefaultAttributes {

	@ModifyReturnValue(method = "getSupplier", at = @At("RETURN"))
	private static AttributeSupplier getSupplier$modifyReturnValue(
			AttributeSupplier original,
			@Local(argsOnly = true) EntityType<? extends LivingEntity> entityType
	) {
		FabricAttributeModification.INSTANCE.patch(entityType, original);
		return original;
	}
}
*///?}
