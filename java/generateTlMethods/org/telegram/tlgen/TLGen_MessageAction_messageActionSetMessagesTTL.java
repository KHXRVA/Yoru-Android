// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_MessageAction_messageActionSetMessagesTTL extends TLGen_MessageAction {
    public static final int constructor = 0x3c134d7b;

    public int period;
    public long auto_setting_from;

    @Override
    public String getName() {
        return "messageActionSetMessagesTTL";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        period = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            auto_setting_from = stream.readInt64(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt32(period);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt64(auto_setting_from);
        }
    }
}
