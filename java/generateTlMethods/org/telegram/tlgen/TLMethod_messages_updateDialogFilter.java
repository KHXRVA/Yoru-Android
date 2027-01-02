// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_updateDialogFilter extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x1ad4a04a;

    private int flags;
    public int id;
    public TLGen_DialogFilter filter;

    @Override
    public String getName() {
        return "messages.updateDialogFilter";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, filter != null);
        stream.writeInt32(flags);
        stream.writeInt32(id);
        if (hasFlag(flags, FLAG_0)) {
            filter.serializeToStream(stream);
        }
    }
}
