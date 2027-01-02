// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_stories_activateStealthMode extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x57bbd166;

    private int flags;
    public boolean past;
    public boolean future;

    @Override
    public String getName() {
        return "stories.activateStealthMode";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, past);
        flags = setFlag(flags, FLAG_1, future);
        stream.writeInt32(flags);
    }
}
