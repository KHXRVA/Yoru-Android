// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_bots_editPreviewMedia extends TLMethod<TLGen_BotPreviewMedia> {
    public static final int constructor = 0x8525606f;

    public TLGen_InputUser bot;
    public String lang_code;
    public TLRPC.InputMedia media;
    public TLRPC.InputMedia new_media;

    @Override
    public String getName() {
        return "bots.editPreviewMedia";
    }

    @Override
    public TLGen_BotPreviewMedia deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_BotPreviewMedia.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        bot.serializeToStream(stream);
        stream.writeString(lang_code);
        media.serializeToStream(stream);
        new_media.serializeToStream(stream);
    }
}
