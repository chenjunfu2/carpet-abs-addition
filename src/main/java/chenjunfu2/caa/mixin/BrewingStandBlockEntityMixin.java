package chenjunfu2.caa.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.block.entity.BrewingStandBlockEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value = BrewingStandBlockEntity.class)
public class BrewingStandBlockEntityMixin
{
	private static Item getNoZeroStack(ItemStack itemStack)
	{
		if(itemStack.isEmpty())
		{
			return ((ItemStackAccessor)(Object)itemStack).getItemRaw();
		}
		
		return itemStack.getItem();
	}
	
	@ModifyExpressionValue(
		method = "craft",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/item/Item;hasRecipeRemainder()Z",
			ordinal = 0
		)
	)
	private static boolean hasRecipeRemainder(boolean original, @Local(ordinal = 0) ItemStack itemStack)
	{
		return getNoZeroStack(itemStack).hasRecipeRemainder();
	}
	
	@ModifyVariable(
		method = "craft",
		at = @At(
			value = "STORE"
		),
		index = 4
	)
	private static ItemStack modifyItemStack(ItemStack old, @Local(ordinal = 0) ItemStack itemStack)
	{
		return new ItemStack(getNoZeroStack(itemStack).getRecipeRemainder());
	}
	
}