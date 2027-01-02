// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_bots_setBotInfo extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xb8dc973e;

    private int flags;
    public TLGen_InputUser bot;
    public String lang_code;
    public String name;
    public String about;
    public String description;
    public TLGen_InputPhoto description_photo;
    public TLGen_InputDocument description_document;

    @Override
    public String getName() {
        return "bots.setBotInfo";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, bot != null);
        flags = setFlag(flags, FLAG_3, name != null);
        flags = setFlag(flags, FLAG_0, about != null);
        flags = setFlag(flags, FLAG_1, description != null);
        flags = setFlag(flags, FLAG_4, description_photo != null);
        flags = setFlag(flags, FLAG_5, description_document != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_2)) {
            bot.serializeToStream(stream);
        }
        stream.writeString(lang_code);
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(name);
        }
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(about);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(description);
        }
        if (hasFlag(flags, FLAG_4)) {
            description_photo.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_5)) {
            description_document.serializeToStream(stream);
        }
    }
}
