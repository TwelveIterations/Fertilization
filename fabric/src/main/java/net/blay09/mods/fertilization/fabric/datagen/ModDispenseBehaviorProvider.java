package net.blay09.mods.fertilization.fabric.datagen;

import net.blay09.mods.fertilization.item.BoneMealDispenseBehavior;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;

import java.util.concurrent.CompletableFuture;

public class ModDispenseBehaviorProvider extends FabricDynamicRegistryProvider {

    public ModDispenseBehaviorProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider registries, Entries entries) {
        entries.add(registries.lookupOrThrow(Registries.DISPENSE_BEHAVIOR), BoneMealDispenseBehavior.KEY);
    }

    @Override
    public String getName() {
        return "Dispense Behaviors";
    }
}
