// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_bots_updateStarRefProgram extends TLMethod<TLGen_StarRefProgram> {
    public static final int constructor = 0x778b5ab3;

    public int flags;
    public TLGen_InputUser bot;
    public int commission_permille;
    public int duration_months;

    @Override
    public String getName() {
        return "bots.updateStarRefProgram";
    }

    @Override
    public TLGen_StarRefProgram deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_StarRefProgram.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        bot.serializeToStream(stream);
        stream.writeInt32(commission_permille);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(duration_months);
        }
    }
}
