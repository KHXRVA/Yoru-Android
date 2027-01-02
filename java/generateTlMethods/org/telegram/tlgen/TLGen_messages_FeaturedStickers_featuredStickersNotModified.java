// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_messages_FeaturedStickers_featuredStickersNotModified extends TLGen_messages_FeaturedStickers {
    public static final int constructor = 0xc6dc0c66;

    public int count;

    @Override
    public String getName() {
        return "messages.featuredStickersNotModified";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        count = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(count);
    }
}
