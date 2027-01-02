// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateManagedBot extends TLGen_Update {
    public static final int constructor = 0x4880ed9a;

    public long user_id;
    public long bot_id;
    public int qts;

    @Override
    public String getName() {
        return "updateManagedBot";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        user_id = stream.readInt64(exception);
        bot_id = stream.readInt64(exception);
        qts = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(user_id);
        stream.writeInt64(bot_id);
        stream.writeInt32(qts);
    }
}
