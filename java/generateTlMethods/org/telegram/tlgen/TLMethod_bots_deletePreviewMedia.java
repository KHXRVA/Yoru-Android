// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_bots_deletePreviewMedia extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x2d0135b3;

    public TLGen_InputUser bot;
    public String lang_code;
    public ArrayList<TLRPC.InputMedia> media = new ArrayList<>();

    @Override
    public String getName() {
        return "bots.deletePreviewMedia";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        bot.serializeToStream(stream);
        stream.writeString(lang_code);
        Vector.serialize(stream, media);
    }
}
