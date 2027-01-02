// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_langpack_getLanguage extends TLMethod<TLGen_LangPackLanguage> {
    public static final int constructor = 0x6a596502;

    public String lang_pack;
    public String lang_code;

    @Override
    public String getName() {
        return "langpack.getLanguage";
    }

    @Override
    public TLGen_LangPackLanguage deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_LangPackLanguage.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(lang_pack);
        stream.writeString(lang_code);
    }
}
