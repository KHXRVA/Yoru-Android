// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

public final class TLMethod_langpack_getLanguages extends TLMethod<Vector<TLGen_LangPackLanguage>> {
    public static final int constructor = 0x42c6978f;

    public String lang_pack;

    @Override
    public String getName() {
        return "langpack.getLanguages";
    }

    @Override
    public Vector<TLGen_LangPackLanguage> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLGen_LangPackLanguage::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(lang_pack);
    }
}
