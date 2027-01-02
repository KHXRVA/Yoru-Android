// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public final class TLGen_Game extends TLObject {
    public static final int constructor = 0xbdf9653b;

    public int flags;
    public long id;
    public long access_hash;
    public String short_name;
    public String title;
    public String description;
    public TLRPC.Photo photo;
    public TLRPC.Document document;

    public static TLGen_Game TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_Game result = TLGen_Game.constructor != constructor ? null : new TLGen_Game();
        return TLdeserialize("game", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "game";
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
    }
}
