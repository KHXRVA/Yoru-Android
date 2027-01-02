// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_channels_setEmojiStickers extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x3cd930b7;

    public TLGen_InputChannel channel;
    public TLGen_InputStickerSet stickerset;

    @Override
    public String getName() {
        return "channels.setEmojiStickers";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        channel.serializeToStream(stream);
        stickerset.serializeToStream(stream);
    }
}
