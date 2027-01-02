// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_saveMusic extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xb26732a9;

    private int flags;
    public boolean unsave;
    public TLGen_InputDocument id;
    public TLGen_InputDocument after_id;

    @Override
    public String getName() {
        return "account.saveMusic";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, unsave);
        flags = setFlag(flags, FLAG_1, after_id != null);
        stream.writeInt32(flags);
        id.serializeToStream(stream);
        if (hasFlag(flags, FLAG_1)) {
            after_id.serializeToStream(stream);
        }
    }
}
