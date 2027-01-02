// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_bots_getPreviewInfo extends TLMethod<TLGen_bots_PreviewInfo> {
    public static final int constructor = 0x423ab3ad;

    public TLGen_InputUser bot;
    public String lang_code;

    @Override
    public String getName() {
        return "bots.getPreviewInfo";
    }

    @Override
    public TLGen_bots_PreviewInfo deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_bots_PreviewInfo.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        bot.serializeToStream(stream);
        stream.writeString(lang_code);
    }
}
