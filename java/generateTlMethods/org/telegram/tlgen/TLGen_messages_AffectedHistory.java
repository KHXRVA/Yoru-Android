// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_messages_AffectedHistory extends TLObject {
    public static final int constructor = 0xb45c69d1;

    public int pts;
    public int pts_count;
    public int offset;

    public static TLGen_messages_AffectedHistory TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_AffectedHistory result = TLGen_messages_AffectedHistory.constructor != constructor ? null : new TLGen_messages_AffectedHistory();
        return TLdeserialize("messages.affectedHistory", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.affectedHistory";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        pts = stream.readInt32(exception);
        pts_count = stream.readInt32(exception);
        offset = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(pts);
        stream.writeInt32(pts_count);
        stream.writeInt32(offset);
    }
}
