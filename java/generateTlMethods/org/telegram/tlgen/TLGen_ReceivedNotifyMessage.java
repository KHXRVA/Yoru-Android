// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_ReceivedNotifyMessage extends TLObject {
    public static final int constructor = 0xa384b779;

    public int id;
    public int flags;

    public static TLGen_ReceivedNotifyMessage TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_ReceivedNotifyMessage result = TLGen_ReceivedNotifyMessage.constructor != constructor ? null : new TLGen_ReceivedNotifyMessage();
        return TLdeserialize("receivedNotifyMessage", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "receivedNotifyMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt32(exception);
        flags = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(id);
        stream.writeInt32(flags);
    }
}
