// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_RecentMeUrl_recentMeUrlStickerSet extends TLGen_RecentMeUrl {
    public static final int constructor = 0xbc0a57dc;

    @Override
    public String getName() {
        return "recentMeUrlStickerSet";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        url = stream.readString(exception);
        set = TLGen_StickerSetCovered.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(url);
        set.serializeToStream(stream);
    }
}
