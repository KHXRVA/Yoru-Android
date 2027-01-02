// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_messages_MessageEditData extends TLObject {
    public static final int constructor = 0x26b5dde6;

    private int flags;
    public boolean caption;

    public static TLGen_messages_MessageEditData TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_MessageEditData result = TLGen_messages_MessageEditData.constructor != constructor ? null : new TLGen_messages_MessageEditData();
        return TLdeserialize("messages.messageEditData", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.messageEditData";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        caption = hasFlag(flags, FLAG_0);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, caption);
        stream.writeInt32(flags);
    }
}
