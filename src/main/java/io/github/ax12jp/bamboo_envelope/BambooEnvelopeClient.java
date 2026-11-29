/*
 * Copyright (c) The Simulated Team / The Creators of Aeronautics
 * Released under the MIT License
 * https://opensource.org
 *
 * Modifications:
 * Copyright (c) 2026 a111111111111
 */
package io.github.ax12jp.bamboo_envelope;

import net.createmod.ponder.foundation.PonderIndex;
import io.github.ax12jp.bamboo_envelope.envelope.ponder.BambooEnvelopePonderPlugin;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(value = BambooEnvelope.MOD_ID, dist = Dist.CLIENT)
public class BambooEnvelopeClient {
    public BambooEnvelopeClient(final IEventBus modBus, final ModContainer container) {
        init();
    }

    public static void init() {
        PonderIndex.addPlugin(new BambooEnvelopePonderPlugin());
    }
}
