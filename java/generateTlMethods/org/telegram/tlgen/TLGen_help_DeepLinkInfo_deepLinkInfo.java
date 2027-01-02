// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_help_DeepLinkInfo_deepLinkInfo extends TLGen_help_DeepLinkInfo {
    public static final int constructor = 0x6a4ee832;

    private int flags;
    public boolean update_app;
    public String message;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();

    @Override
    public String getName() {
        return "help.deepLinkInfo";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        update_app = hasFlag(flags, FLAG_0);
        message = stream.readString(exception);
        if (hasFlag(flags, FLAG_1)) {
            entities = Vector.deserialize(stream, TLRPC.MessageEntity::TLdeserialize, exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, update_app);
        stream.writeInt32(flags);
        stream.writeString(message);
        if (hasFlag(flags, FLAG_1)) {
            Vector.serialize(stream, entities);
        }
    }
}
