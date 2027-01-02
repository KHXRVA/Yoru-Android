// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_clickSponsoredMessage extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x8235057e;

    private int flags;
    public boolean media;
    public boolean fullscreen;
    public byte[] random_id;

    @Override
    public String getName() {
        return "messages.clickSponsoredMessage";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, media);
        flags = setFlag(flags, FLAG_1, fullscreen);
        stream.writeInt32(flags);
        stream.writeByteArray(random_id);
    }
}
