package io.github.ax12jp.bamboo_envelope.envelope;

import dev.ryanhcode.sable.physics.callback.FragileBlockCallback;

public class EnvelopeFragileCallBack extends FragileBlockCallback {
    public static final EnvelopeFragileCallBack INSTANCE  = new EnvelopeFragileCallBack();

    @Override
    public double getTriggerVelocity(){
        return 10;
    }
}
