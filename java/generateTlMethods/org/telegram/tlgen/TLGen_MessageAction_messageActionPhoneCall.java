// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionPhoneCall extends TLGen_MessageAction {
    public static final int constructor = 0x80e11a7f;

    public long call_id;

    @Override
    public String getName() {
        return "messageActionPhoneCall";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        video = hasFlag(flags, FLAG_2);
        call_id = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_0)) {
            reason = TLGen_PhoneCallDiscardReason.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            duration = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, video);
        stream.writeInt32(flags);
        stream.writeInt64(call_id);
        if (hasFlag(flags, FLAG_0)) {
            reason.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(duration);
        }
    }
}
