package dev.obscuria.fragmentum.mixin;

//? 1.20.1 {
import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import dev.obscuria.fragmentum.common.data.ItemDataImpl;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemStack.class)
@MixinEnvironment(type = MixinEnvironment.Env.DEFAULT)
public abstract class MixinItemStack {

	//? fabric {
	/*@Inject(method = "<init>(Lnet/minecraft/world/level/ItemLike;I)V", at = @At("TAIL"))
	private void init$onTail(ItemLike itemLike, int count, CallbackInfo ci) {
		ItemDataImpl.INSTANCE.onItemStackInit((ItemStack) (Object) this);
	}
	*///?}

	//? forge {
	@Inject(method = "<init>(Lnet/minecraft/world/level/ItemLike;ILnet/minecraft/nbt/CompoundTag;)V", at = @At("TAIL"))
	private void init$onTail(ItemLike itemLike, int count, net.minecraft.nbt.CompoundTag tag, CallbackInfo ci) {
		ItemDataImpl.INSTANCE.onItemStackInit((ItemStack) (Object) this);
	}
	//?}
}
//?}
