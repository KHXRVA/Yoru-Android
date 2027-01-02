// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChatInvite_chatInvitePeek extends TLGen_ChatInvite {
    public static final int constructor = 0x61695cb0;

    @Override
    public String getName() {
        return "chatInvitePeek";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        chat = TLGen_Chat.TLdeserialize(stream, stream.readInt32(exception), exception);
        expires = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        chat.serializeToStream(stream);
        stream.writeInt32(expires);
    }
}
