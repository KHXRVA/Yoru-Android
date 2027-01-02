// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Update_updateReadMessagesContents extends TLGen_Update {
    public static final int constructor = 0xf8227181;

    private int flags;
    public ArrayList<Integer> messages = new ArrayList<>();
    public int pts;
    public int pts_count;
    public int date;

    @Override
    public String getName() {
        return "updateReadMessagesContents";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        messages = Vector.deserializeInt(stream, exception);
        pts = stream.readInt32(exception);
        pts_count = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            date = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        Vector.serializeInt(stream, messages);
        stream.writeInt32(pts);
        stream.writeInt32(pts_count);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(date);
        }
    }
}
