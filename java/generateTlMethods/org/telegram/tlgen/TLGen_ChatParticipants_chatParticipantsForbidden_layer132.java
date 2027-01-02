// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;

final class TLGen_ChatParticipants_chatParticipantsForbidden_layer132 extends TLGen_ChatParticipants_chatParticipantsForbidden {
    public static final int constructor = 0xfc900c2b;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        chat_id = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            self_participant = TLRPC.ChatParticipant.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }
}
