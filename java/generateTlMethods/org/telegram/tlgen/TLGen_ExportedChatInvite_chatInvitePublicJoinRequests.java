// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ExportedChatInvite_chatInvitePublicJoinRequests extends TLGen_ExportedChatInvite {
    public static final int constructor = 0xed107ab7;

    @Override
    public String getName() {
        return "chatInvitePublicJoinRequests";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
