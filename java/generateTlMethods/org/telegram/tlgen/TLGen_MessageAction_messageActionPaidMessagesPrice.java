// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_MessageAction_messageActionPaidMessagesPrice extends TLGen_MessageAction {
    public static final int constructor = 0x84b88578;

    public boolean broadcast_messages_allowed;
    public long stars;

    @Override
    public String getName() {
        return "messageActionPaidMessagesPrice";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        broadcast_messages_allowed = hasFlag(flags, FLAG_0);
        stars = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, broadcast_messages_allowed);
        stream.writeInt32(flags);
        stream.writeInt64(stars);
    }
}
