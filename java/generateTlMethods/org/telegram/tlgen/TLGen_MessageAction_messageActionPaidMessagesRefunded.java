// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionPaidMessagesRefunded extends TLGen_MessageAction {
    public static final int constructor = 0xac1f1fcd;

    public int count;
    public long stars;

    @Override
    public String getName() {
        return "messageActionPaidMessagesRefunded";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        count = stream.readInt32(exception);
        stars = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(count);
        stream.writeInt64(stars);
    }
}
