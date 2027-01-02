// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_chatlists;

public final class TLGen_chatlists_ExportedChatlistInvite extends TLObject {
    public static final int constructor = 0x10e6e3a6;

    public TLGen_DialogFilter filter;
    public TL_chatlists.TL_exportedChatlistInvite invite;

    public static TLGen_chatlists_ExportedChatlistInvite TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_chatlists_ExportedChatlistInvite result = TLGen_chatlists_ExportedChatlistInvite.constructor != constructor ? null : new TLGen_chatlists_ExportedChatlistInvite();
        return TLdeserialize("chatlists.exportedChatlistInvite", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "chatlists.exportedChatlistInvite";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        filter = TLGen_DialogFilter.TLdeserialize(stream, stream.readInt32(exception), exception);
        invite = TL_chatlists.TL_exportedChatlistInvite.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        filter.serializeToStream(stream);
        invite.serializeToStream(stream);
    }
}
