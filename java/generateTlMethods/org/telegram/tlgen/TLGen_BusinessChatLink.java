// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_BusinessChatLink extends TLObject {
    public static final int constructor = 0xb4ae666f;

    private int flags;
    public String link;
    public String message;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public String title;
    public int views;

    public static TLGen_BusinessChatLink TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_BusinessChatLink result = TLGen_BusinessChatLink.constructor != constructor ? null : new TLGen_BusinessChatLink();
        return TLdeserialize("businessChatLink", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "businessChatLink";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        link = stream.readString(exception);
        message = stream.readString(exception);
        if (hasFlag(flags, FLAG_0)) {
            entities = Vector.deserialize(stream, TLRPC.MessageEntity::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            title = stream.readString(exception);
        }
        views = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeString(link);
        stream.writeString(message);
        if (hasFlag(flags, FLAG_0)) {
            Vector.serialize(stream, entities);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(title);
        }
        stream.writeInt32(views);
    }
}
