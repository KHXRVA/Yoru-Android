// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_langpack_getStrings extends TLMethod<Vector<TLGen_LangPackString>> {
    public static final int constructor = 0xefea3803;

    public String lang_pack;
    public String lang_code;
    public ArrayList<String> keys = new ArrayList<>();

    @Override
    public String getName() {
        return "langpack.getStrings";
    }

    @Override
    public Vector<TLGen_LangPackString> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLGen_LangPackString::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(lang_pack);
        stream.writeString(lang_code);
        Vector.serializeString(stream, keys);
    }
}
