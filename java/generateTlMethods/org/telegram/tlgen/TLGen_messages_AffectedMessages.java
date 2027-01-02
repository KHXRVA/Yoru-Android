// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_messages_AffectedMessages extends TLObject {
    public static final int constructor = 0x84d19185;

    public int pts;
    public int pts_count;

    public static TLGen_messages_AffectedMessages TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_AffectedMessages result = TLGen_messages_AffectedMessages.constructor != constructor ? null : new TLGen_messages_AffectedMessages();
        return TLdeserialize("messages.affectedMessages", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.affectedMessages";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        pts = stream.readInt32(exception);
        pts_count = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(pts);
        stream.writeInt32(pts_count);
    }
}
