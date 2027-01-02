// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_RecentMeUrl_recentMeUrlChatInvite extends TLGen_RecentMeUrl {
    public static final int constructor = 0xeb49081d;

    @Override
    public String getName() {
        return "recentMeUrlChatInvite";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        url = stream.readString(exception);
        chat_invite = TLGen_ChatInvite.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(url);
        chat_invite.serializeToStream(stream);
    }
}
