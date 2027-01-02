// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public final class TLGen_BotPreviewMedia extends TLObject {
    public static final int constructor = 0x23e91ba3;

    public int date;
    public TLRPC.MessageMedia media;

    public static TLGen_BotPreviewMedia TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_BotPreviewMedia result = TLGen_BotPreviewMedia.constructor != constructor ? null : new TLGen_BotPreviewMedia();
        return TLdeserialize("botPreviewMedia", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "botPreviewMedia";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        date = stream.readInt32(exception);
        media = TLRPC.MessageMedia.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(date);
        media.serializeToStream(stream);
    }
}
