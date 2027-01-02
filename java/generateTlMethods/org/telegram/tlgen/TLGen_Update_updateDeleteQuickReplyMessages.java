// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Update_updateDeleteQuickReplyMessages extends TLGen_Update {
    public static final int constructor = 0x566fe7cd;

    public int shortcut_id;
    public ArrayList<Integer> messages = new ArrayList<>();

    @Override
    public String getName() {
        return "updateDeleteQuickReplyMessages";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        shortcut_id = stream.readInt32(exception);
        messages = Vector.deserializeInt(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(shortcut_id);
        Vector.serializeInt(stream, messages);
    }
}
