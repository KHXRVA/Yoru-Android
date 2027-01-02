// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_AffectedFoundMessages extends TLObject {
    public static final int constructor = 0xef8d3e6c;

    public int pts;
    public int pts_count;
    public int offset;
    public ArrayList<Integer> messages = new ArrayList<>();

    public static TLGen_messages_AffectedFoundMessages TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_AffectedFoundMessages result = TLGen_messages_AffectedFoundMessages.constructor != constructor ? null : new TLGen_messages_AffectedFoundMessages();
        return TLdeserialize("messages.affectedFoundMessages", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.affectedFoundMessages";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        pts = stream.readInt32(exception);
        pts_count = stream.readInt32(exception);
        offset = stream.readInt32(exception);
        messages = Vector.deserializeInt(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(pts);
        stream.writeInt32(pts_count);
        stream.writeInt32(offset);
        Vector.serializeInt(stream, messages);
    }
}
