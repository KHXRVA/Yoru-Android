// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_LangPackDifference extends TLObject {
    public static final int constructor = 0xf385c1f6;

    public String lang_code;
    public int from_version;
    public int version;
    public ArrayList<TLGen_LangPackString> strings = new ArrayList<>();

    public static TLGen_LangPackDifference TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_LangPackDifference result = TLGen_LangPackDifference.constructor != constructor ? null : new TLGen_LangPackDifference();
        return TLdeserialize("langPackDifference", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "langPackDifference";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        lang_code = stream.readString(exception);
        from_version = stream.readInt32(exception);
        version = stream.readInt32(exception);
        strings = Vector.deserialize(stream, TLGen_LangPackString::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(lang_code);
        stream.writeInt32(from_version);
        stream.writeInt32(version);
        Vector.serialize(stream, strings);
    }
}
