// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionNoForwardsRequest extends TLGen_MessageAction {
    public static final int constructor = 0x3e2793ba;

    public boolean expired;
    public boolean prev_value;
    public boolean new_value;

    @Override
    public String getName() {
        return "messageActionNoForwardsRequest";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        expired = hasFlag(flags, FLAG_0);
        prev_value = stream.readBool(exception);
        new_value = stream.readBool(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, expired);
        stream.writeInt32(flags);
        stream.writeBool(prev_value);
        stream.writeBool(new_value);
    }
}
