/*
 * Copyright (c) The Simulated Team / The Creators of Aeronautics
 * Released under the MIT License
 * https://opensource.org
 *
 * Modifications:
 * Copyright (c) 2026 a111111111111
 */
package net.example.bamboo_envelope.envelope.ponder;

import dev.eriksonn.aeronautics.content.ponder.scenes.HotAirScenes;
import net.createmod.ponder.api.registration.PonderSceneRegistrationHelper;
import net.example.bamboo_envelope.BambooEnvelope;
import net.minecraft.resources.ResourceLocation;

import java.util.ArrayList;
import java.util.List;

public class EnvelopePonder {

    public static void register(final PonderSceneRegistrationHelper<ResourceLocation> registry) {
        //final PonderSceneRegistrationHelper<ItemProviderEntry<?, ?>> helper = registry.withKeyFunction(DeferredHolder::getId);

//        helper.forComponents(EnvelopeBlock.BAMBOO_ENVELOPE_BLOCK, EnvelopeBlock.BAMBOO_ENVELOPE_ENCASED_SHAFT)
//                .addStoryBoard(ResourceLocation.fromNamespaceAndPath("aeronautics", "hot_air/envelope"), HotAirScenes::envelope)
//                ;

        List<ResourceLocation> components = new ArrayList<>();

        components.add(ResourceLocation.fromNamespaceAndPath(BambooEnvelope.MOD_ID, "bamboo_envelope"));
        components.add(ResourceLocation.fromNamespaceAndPath(BambooEnvelope.MOD_ID, "bamboo_envelope_encased_shaft"));

        ResourceLocation envelope_ponder = ResourceLocation.fromNamespaceAndPath("aeronautics", "hot_air/envelope");

        registry.forComponents(components)
                .addStoryBoard(envelope_ponder, HotAirScenes::envelope);

    }

}
