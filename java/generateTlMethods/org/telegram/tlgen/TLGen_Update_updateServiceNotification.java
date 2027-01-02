// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Update_updateServiceNotification extends TLGen_Update {
    public static final int constructor = 0xebe46819;

    public int flags;
    public boolean popup;
    public boolean invert_media;
    public int inbox_date;
    public String type;
    public String message;
    public TLRPC.MessageMedia media;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();

    @Override
    public String getName() {
        return "updateServiceNotification";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        popup = hasFlag(flags, FLAG_0);
        invert_media = hasFlag(flags, FLAG_2);
        if (hasFlag(flags, FLAG_1)) {
            inbox_date = stream.readInt32(exception);
        }
        type = stream.readString(exception);
        message = stream.readString(exception);
        media = TLRPC.MessageMedia.TLdeserialize(stream, stream.readInt32(exception), exception);
        entities = Vector.deserialize(stream, TLRPC.MessageEntity::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, popup);
        flags = setFlag(flags, FLAG_2, invert_media);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(inbox_date);
        }
        stream.writeString(type);
        stream.writeString(message);
        media.serializeToStream(stream);
        Vector.serialize(stream, entities);
    }
}
