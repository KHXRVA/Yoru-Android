// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChatInvite_chatInviteAlready extends TLGen_ChatInvite {
    public static final int constructor = 0x5a686d7c;

    @Override
    public String getName() {
        return "chatInviteAlready";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        chat = TLGen_Chat.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        chat.serializeToStream(stream);
    }
}
