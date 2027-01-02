// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_langpack_getLangPack extends TLMethod<TLGen_LangPackDifference> {
    public static final int constructor = 0xf2f2330a;

    public String lang_pack;
    public String lang_code;

    @Override
    public String getName() {
        return "langpack.getLangPack";
    }

    @Override
    public TLGen_LangPackDifference deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_LangPackDifference.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(lang_pack);
        stream.writeString(lang_code);
    }
}
