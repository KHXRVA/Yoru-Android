// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Update_updateDeleteMessages extends TLGen_Update {
    public static final int constructor = 0xa20db0e5;

    public ArrayList<Integer> messages = new ArrayList<>();
    public int pts;
    public int pts_count;

    @Override
    public String getName() {
        return "updateDeleteMessages";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        messages = Vector.deserializeInt(stream, exception);
        pts = stream.readInt32(exception);
        pts_count = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serializeInt(stream, messages);
        stream.writeInt32(pts);
        stream.writeInt32(pts_count);
    }
}
