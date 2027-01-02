// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_checkChatInvite extends TLMethod<TLGen_ChatInvite> {
    public static final int constructor = 0x3eadb1bb;

    public String hash;

    @Override
    public String getName() {
        return "messages.checkChatInvite";
    }

    @Override
    public TLGen_ChatInvite deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_ChatInvite.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(hash);
    }
}
