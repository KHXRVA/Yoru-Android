// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_BotApp_botApp extends TLGen_BotApp {
    public static final int constructor = 0x95fcd1d6;

    private int flags;
    public String description;
    public TLRPC.Photo photo;
    public TLRPC.Document document;
    public long hash;

    @Override
    public String getName() {
        return "botApp";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        id = stream.readInt64(exception);
        access_hash = stream.readInt64(exception);
        short_name = stream.readString(exception);
        title = stream.readString(exception);
        description = stream.readString(exception);
        photo = TLRPC.Photo.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_0)) {
            document = TLRPC.Document.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        hash = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt64(id);
        stream.writeInt64(access_hash);
        stream.writeString(short_name);
        stream.writeString(title);
        stream.writeString(description);
        photo.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            document.serializeToStream(stream);
        }
        stream.writeInt64(hash);
    }
}
