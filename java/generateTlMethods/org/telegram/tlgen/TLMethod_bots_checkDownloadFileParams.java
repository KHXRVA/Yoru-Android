// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_bots_checkDownloadFileParams extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x50077589;

    public TLGen_InputUser bot;
    public String file_name;
    public String url;

    @Override
    public String getName() {
        return "bots.checkDownloadFileParams";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        bot.serializeToStream(stream);
        stream.writeString(file_name);
        stream.writeString(url);
    }
}
