// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionDefaultBannedRights extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0x2df5fc0a;

    public TLRPC.TL_chatBannedRights prev_banned_rights;
    public TLRPC.TL_chatBannedRights new_banned_rights;

    @Override
    public String getName() {
        return "channelAdminLogEventActionDefaultBannedRights";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        prev_banned_rights = TLRPC.TL_chatBannedRights.TLdeserialize(stream, stream.readInt32(exception), exception);
        new_banned_rights = TLRPC.TL_chatBannedRights.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        prev_banned_rights.serializeToStream(stream);
        new_banned_rights.serializeToStream(stream);
    }
}
