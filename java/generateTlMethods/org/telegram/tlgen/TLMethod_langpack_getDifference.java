// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_langpack_getDifference extends TLMethod<TLGen_LangPackDifference> {
    public static final int constructor = 0xcd984aa5;

    public String lang_pack;
    public String lang_code;
    public int from_version;

    @Override
    public String getName() {
        return "langpack.getDifference";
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
        stream.writeInt32(from_version);
    }
}
