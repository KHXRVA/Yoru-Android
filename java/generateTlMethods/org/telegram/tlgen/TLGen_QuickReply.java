// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_QuickReply extends TLObject {
    public static final int constructor = 0x697102b;

    public int shortcut_id;
    public String shortcut;
    public int top_message;
    public int count;

    public static TLGen_QuickReply TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_QuickReply result = TLGen_QuickReply.constructor != constructor ? null : new TLGen_QuickReply();
        return TLdeserialize("quickReply", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "quickReply";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        shortcut_id = stream.readInt32(exception);
        shortcut = stream.readString(exception);
        top_message = stream.readInt32(exception);
        count = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(shortcut_id);
        stream.writeString(shortcut);
        stream.writeInt32(top_message);
        stream.writeInt32(count);
    }
}
