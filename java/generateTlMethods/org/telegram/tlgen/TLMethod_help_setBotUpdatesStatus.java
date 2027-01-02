// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_help_setBotUpdatesStatus extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xec22cfcd;

    public int pending_updates_count;
    public String message;

    @Override
    public String getName() {
        return "help.setBotUpdatesStatus";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(pending_updates_count);
        stream.writeString(message);
    }
}
