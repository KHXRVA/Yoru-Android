// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_InputBusinessChatLink extends TLObject {
    public static final int constructor = 0x11679fa7;

    public int flags;
    public String message;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public String title;

    public static TLGen_InputBusinessChatLink TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_InputBusinessChatLink result = TLGen_InputBusinessChatLink.constructor != constructor ? null : new TLGen_InputBusinessChatLink();
        return TLdeserialize("inputBusinessChatLink", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "inputBusinessChatLink";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        message = stream.readString(exception);
        if (hasFlag(flags, FLAG_0)) {
            entities = Vector.deserialize(stream, TLRPC.MessageEntity::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            title = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeString(message);
        if (hasFlag(flags, FLAG_0)) {
            Vector.serialize(stream, entities);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(title);
        }
    }
}
