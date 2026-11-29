/*
 * Copyright (c) The Simulated Team / The Creators of Aeronautics
 * Released under the MIT License
 * https://opensource.org
 *
 * Modifications:
 * Copyright (c) 2026 a111111111111
 */
package io.github.ax12jp.bamboo_envelope.envelope;

import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.kinetics.base.ShaftRenderer;
import com.simibubi.create.content.kinetics.base.SingleAxisRotatingVisual;
import com.tterrag.registrate.util.entry.BlockEntityEntry;
import dev.simulated_team.simulated.registrate.SimulatedRegistrate;
import io.github.ax12jp.bamboo_envelope.BambooEnvelope;

public class BlockEntityTypes {
    private static final SimulatedRegistrate REGISTRATE = BambooEnvelope.getRegistrate();

    public static final BlockEntityEntry<KineticBlockEntity> ENVELOPE_ENCASED_SHAFT = REGISTRATE
            .blockEntity("envelope_encased_shaft", KineticBlockEntity::new)
            .visual(() -> SingleAxisRotatingVisual::shaft, false)
            .validBlock((EnvelopeBlock.BAMBOO_ENVELOPE_ENCASED_SHAFT))
            .renderer(() -> ShaftRenderer::new)
            .register();

    public static void init() {
    }
}
