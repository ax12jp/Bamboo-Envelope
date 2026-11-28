/*
 * Copyright (c) The Simulated Team / The Creators of Aeronautics
 * Released under the MIT License
 * https://opensource.org
 *
 * Modifications:
 * Copyright (c) 2026 a111111111111
 */

package net.example.bamboo_envelope;

import com.tterrag.registrate.util.nullness.NonNullSupplier;
import dev.eriksonn.aeronautics.Aeronautics;
import dev.eriksonn.aeronautics.registry.AeroRegistrate;
import dev.simulated_team.simulated.registrate.SimulatedRegistrate;
import net.example.bamboo_envelope.envelope.BlockEntityTypes;
import net.example.bamboo_envelope.envelope.EnvelopeBlock;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;



@Mod(BambooEnvelope.MOD_ID)
public class BambooEnvelope {

    public static final String MOD_ID = "bamboo_envelope";

    private static final NonNullSupplier<AeroRegistrate> REGISTRATE = NonNullSupplier.lazy(() ->
            (AeroRegistrate) new AeroRegistrate(Aeronautics.path("aeronautics"), MOD_ID).defaultCreativeTab((ResourceKey<CreativeModeTab>) null));


    public BambooEnvelope(IEventBus modEventBus, ModContainer modContainer) {
        BambooEnvelope.getRegistrate().registerEventListeners(modEventBus);
        EnvelopeBlock.init();
        BlockEntityTypes.init();
    }

    public static AeroRegistrate getRegistrate() {
        return REGISTRATE.get();
    }

    public static ResourceLocation path(final String path) {
        return ResourceLocation.tryBuild(MOD_ID, path);
    }

}