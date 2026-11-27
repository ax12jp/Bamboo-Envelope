/*
 * Copyright (c) The Simulated Team / The Creators of Aeronautics
 * Released under the MIT License
 * https://opensource.org
 *
 * Modifications:
 * Copyright (c) 2026 a111111111111
 */

package net.example.bamboo_envelope.envelope;


import com.simibubi.create.foundation.data.SharedProperties;
import com.simibubi.create.foundation.utility.DyeHelper;
import com.tterrag.registrate.builders.BlockBuilder;
import com.tterrag.registrate.providers.RegistrateRecipeProvider;
import com.tterrag.registrate.util.nullness.NonNullUnaryOperator;
import dev.eriksonn.aeronautics.Aeronautics;
import dev.eriksonn.aeronautics.index.AeroBlocks;
import dev.eriksonn.aeronautics.index.AeroSoundEvents;
import dev.eriksonn.aeronautics.index.AeroTags;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.index.SimTags;
import dev.simulated_team.simulated.index.sounds.SimLazySoundType;
import dev.simulated_team.simulated.registrate.SimulatedRegistrate;
import com.tterrag.registrate.util.entry.BlockEntry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FireBlock;
import net.minecraft.world.level.block.state.BlockState;

public class EnvelopeBlock {
    private static final SimulatedRegistrate REGISTRATE = Aeronautics.getRegistrate();


    private static Boolean neverSpawn(final BlockState state, final BlockGetter blockGetter, final BlockPos pos, final EntityType<?> entity) {
        return false;
    }

    public static final BlockEntry<BambooEnvelopeBlock> BAMBOO_ENVELOPE_BLOCK = REGISTRATE
            .block("bamboo_envelope", BambooEnvelopeBlock::new)
            .lang("Bamboo Envelope")
            .initialProperties(SharedProperties::wooden)
            .properties(p -> p.isValidSpawn(EnvelopeBlock::neverSpawn))
            .properties(p -> p.sound(new SimLazySoundType(1.0f, 1.0f,
                    AeroSoundEvents.ENVELOPE_BREAK::event,
                    () -> SoundEvents.WOOL_STEP,
                    AeroSoundEvents.ENVELOPE_PLACE::event,
                    AeroSoundEvents.ENVELOPE_HIT::event,
                    () -> SoundEvents.WOOL_FALL)))
            .properties(p -> p.mapColor(DyeColor.WHITE))
            .blockstate((c, p) -> p.simpleBlock(c.get(), p.models()
                    .cubeAll(c.getName(), p.modLoc("block/envelope_bamboo"))))
            .recipe((c, p) -> {
                ShapedRecipeBuilder.shaped(RecipeCategory.MISC, c.get(), 1)
                        .pattern("BSB")
                        .pattern("S S")
                        .pattern("BSB")
                        .define('B', Items.BAMBOO)
                        .define('S', Items.STICK)
                        .group("aeronautics:envelope")
                        .unlockedBy("has_ingredient", RegistrateRecipeProvider.has(Items.BAMBOO))
                        .save(p);
            })
            .tag(AeroTags.BlockTags.ENVELOPE)
            .tag(net.minecraft.tags.BlockTags.MINEABLE_WITH_AXE)
            .transform(flammable(30, 60))
            .item()
            .tag(AeroTags.ItemTags.ENVELOPE)
            .tag(AeroTags.ItemTags.SHAFTLESS_ENVELOPE)
            .build()
            .register();



    private static <B extends Block, R> NonNullUnaryOperator<BlockBuilder<B, R>> flammable(final int encouragement, final int flamability) {
        return builder -> builder.onRegisterAfter(Registries.BLOCK, block -> ((FireBlock) Blocks.FIRE)
                .setFlammable(block, encouragement, flamability));
    }
}
