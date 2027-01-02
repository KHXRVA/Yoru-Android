// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_chatlists_deleteExportedInvite extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x719c5c5e;

    public TLGen_InputChatlist chatlist;
    public String slug;

    @Override
    public String getName() {
        return "chatlists.deleteExportedInvite";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        chatlist.serializeToStream(stream);
        stream.writeString(slug);
    }
}
