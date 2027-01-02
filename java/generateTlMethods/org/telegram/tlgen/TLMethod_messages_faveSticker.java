// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_faveSticker extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xb9ffc55b;

    public TLGen_InputDocument id;
    public boolean unfave;

    @Override
    public String getName() {
        return "messages.faveSticker";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        id.serializeToStream(stream);
        stream.writeBool(unfave);
    }
}
