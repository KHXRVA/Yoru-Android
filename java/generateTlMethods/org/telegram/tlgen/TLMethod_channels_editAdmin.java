// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_channels_editAdmin extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x9a98ad68;

    private int flags;
    public TLGen_InputChannel channel;
    public TLGen_InputUser user_id;
    public TLRPC.TL_chatAdminRights admin_rights;
    public String rank;

    @Override
    public String getName() {
        return "channels.editAdmin";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, rank != null);
        stream.writeInt32(flags);
        channel.serializeToStream(stream);
        user_id.serializeToStream(stream);
        admin_rights.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(rank);
        }
    }
}
