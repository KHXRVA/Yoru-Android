// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_chatlists_getExportedInvites extends TLMethod<TLGen_chatlists_ExportedInvites> {
    public static final int constructor = 0xce03da83;

    public TLGen_InputChatlist chatlist;

    @Override
    public String getName() {
        return "chatlists.getExportedInvites";
    }

    @Override
    public TLGen_chatlists_ExportedInvites deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_chatlists_ExportedInvites.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        chatlist.serializeToStream(stream);
    }
}
