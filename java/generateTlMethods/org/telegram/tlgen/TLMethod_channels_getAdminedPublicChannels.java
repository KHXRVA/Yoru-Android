// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_channels_getAdminedPublicChannels extends TLMethod<TLGen_messages_Chats> {
    public static final int constructor = 0xf8b036af;

    private int flags;
    public boolean by_location;
    public boolean check_limit;
    public boolean for_personal;
    public boolean for_community_peer;

    @Override
    public String getName() {
        return "channels.getAdminedPublicChannels";
    }

    @Override
    public TLGen_messages_Chats deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_Chats.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, by_location);
        flags = setFlag(flags, FLAG_1, check_limit);
        flags = setFlag(flags, FLAG_2, for_personal);
        flags = setFlag(flags, FLAG_3, for_community_peer);
        stream.writeInt32(flags);
    }
}
