package net.blay09.mods.fertilization.item;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;

import java.util.List;

import static net.blay09.mods.fertilization.Fertilization.id;

public class BoneMealDispenseBehavior implements DispenseBehavior {

    public static final ResourceKey<List<DispenseBehavior>> KEY = ResourceKey.create(Registries.DISPENSE_BEHAVIOR, id("bone_meal"));
    public static final BoneMealDispenseBehavior INSTANCE = new BoneMealDispenseBehavior();
    public static final MapCodec<BoneMealDispenseBehavior> MAP_CODEC = MapCodec.unit(INSTANCE);

    @Override
    public DispenseResult execute(BlockSource source, ItemStack itemStack) {
        final var level = source.level();
        var pos = source.pos().relative(source.state().getValue(DispenserBlock.FACING));
        var state = level.getBlockState(pos);

        if (itemStack.getItem() instanceof CompressedBoneMealItem boneMealItem) {
            if (boneMealItem.applyBoneMeal(level, pos, state, itemStack, null) != InteractionResult.SUCCESS) {
                return DispenseResult.stoppingFailure();
            }
            level.levelEvent(2005, pos, 0);
            itemStack.shrink(1);
            return DispenseResult.success(itemStack);
        }

        if (itemStack.getItem() instanceof FloristsBoneMealItem boneMealItem) {
            // When facing air, target the block below instead to spawn flowers nearby.
            if (state.isAir()) {
                pos = pos.below();
                state = level.getBlockState(pos);
            }
            if (boneMealItem.applyBoneMeal(level, pos, state, itemStack, null)) {
                return DispenseResult.success(itemStack);
            }
        }

        return DispenseResult.stoppingFailure();
    }

    @Override
    public MapCodec<? extends DispenseBehavior> codec() {
        return MAP_CODEC;
    }
}
