// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionNoForwardsToggle extends TLGen_MessageAction {
    public static final int constructor = 0xbf7d6572;

    public boolean prev_value;
    public boolean new_value;

    @Override
    public String getName() {
        return "messageActionNoForwardsToggle";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        prev_value = stream.readBool(exception);
        new_value = stream.readBool(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeBool(prev_value);
        stream.writeBool(new_value);
    }
}
