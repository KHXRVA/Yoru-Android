// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateDeleteQuickReply extends TLGen_Update {
    public static final int constructor = 0x53e6f1ec;

    public int shortcut_id;

    @Override
    public String getName() {
        return "updateDeleteQuickReply";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        shortcut_id = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(shortcut_id);
    }
}
