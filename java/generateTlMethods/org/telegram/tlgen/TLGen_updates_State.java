// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_updates_State extends TLObject {
    public static final int constructor = 0xa56c2a3e;

    public int pts;
    public int qts;
    public int date;
    public int seq;
    public int unread_count;

    public static TLGen_updates_State TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_updates_State result = TLGen_updates_State.constructor != constructor ? null : new TLGen_updates_State();
        return TLdeserialize("updates.state", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "updates.state";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        pts = stream.readInt32(exception);
        qts = stream.readInt32(exception);
        date = stream.readInt32(exception);
        seq = stream.readInt32(exception);
        unread_count = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(pts);
        stream.writeInt32(qts);
        stream.writeInt32(date);
        stream.writeInt32(seq);
        stream.writeInt32(unread_count);
    }
}
