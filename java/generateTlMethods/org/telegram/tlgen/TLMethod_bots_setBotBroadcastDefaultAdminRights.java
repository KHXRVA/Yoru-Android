// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_bots_setBotBroadcastDefaultAdminRights extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x788464e1;

    public TLRPC.TL_chatAdminRights admin_rights;

    @Override
    public String getName() {
        return "bots.setBotBroadcastDefaultAdminRights";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        admin_rights.serializeToStream(stream);
    }
}
