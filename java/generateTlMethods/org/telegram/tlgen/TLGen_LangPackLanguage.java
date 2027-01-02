// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_LangPackLanguage extends TLObject {
    public static final int constructor = 0xeeca5ce3;

    private int flags;
    public boolean official;
    public boolean rtl;
    public boolean beta;
    public String name;
    public String native_name;
    public String lang_code;
    public String base_lang_code;
    public String plural_code;
    public int strings_count;
    public int translated_count;
    public String translations_url;

    public static TLGen_LangPackLanguage TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_LangPackLanguage result = TLGen_LangPackLanguage.constructor != constructor ? null : new TLGen_LangPackLanguage();
        return TLdeserialize("langPackLanguage", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "langPackLanguage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        official = hasFlag(flags, FLAG_0);
        rtl = hasFlag(flags, FLAG_2);
        beta = hasFlag(flags, FLAG_3);
        name = stream.readString(exception);
        native_name = stream.readString(exception);
        lang_code = stream.readString(exception);
        if (hasFlag(flags, FLAG_1)) {
            base_lang_code = stream.readString(exception);
        }
        plural_code = stream.readString(exception);
        strings_count = stream.readInt32(exception);
        translated_count = stream.readInt32(exception);
        translations_url = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, official);
        flags = setFlag(flags, FLAG_2, rtl);
        flags = setFlag(flags, FLAG_3, beta);
        stream.writeInt32(flags);
        stream.writeString(name);
        stream.writeString(native_name);
        stream.writeString(lang_code);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(base_lang_code);
        }
        stream.writeString(plural_code);
        stream.writeInt32(strings_count);
        stream.writeInt32(translated_count);
        stream.writeString(translations_url);
    }
}
