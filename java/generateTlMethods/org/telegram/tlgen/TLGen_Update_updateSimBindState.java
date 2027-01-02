// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateSimBindState extends TLGen_Update {
    public static final int constructor = 0xc5adbac5;

    public TLGen_account_SimBindState state;

    @Override
    public String getName() {
        return "updateSimBindState";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        state = TLGen_account_SimBindState.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        state.serializeToStream(stream);
    }
}
