// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public final class TLGen_StarGiftCollection extends TLObject {
    public static final int constructor = 0x9d6b13b0;

    public int flags;
    public int collection_id;
    public String title;
    public TLRPC.Document icon;
    public int gifts_count;
    public long hash;

    public static TLGen_StarGiftCollection TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_StarGiftCollection result = TLGen_StarGiftCollection.constructor != constructor ? null : new TLGen_StarGiftCollection();
        return TLdeserialize("starGiftCollection", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "starGiftCollection";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        collection_id = stream.readInt32(exception);
        title = stream.readString(exception);
        if (hasFlag(flags, FLAG_0)) {
            icon = TLRPC.Document.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        gifts_count = stream.readInt32(exception);
        hash = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt32(collection_id);
        stream.writeString(title);
        if (hasFlag(flags, FLAG_0)) {
            icon.serializeToStream(stream);
        }
        stream.writeInt32(gifts_count);
        stream.writeInt64(hash);
    }
}
