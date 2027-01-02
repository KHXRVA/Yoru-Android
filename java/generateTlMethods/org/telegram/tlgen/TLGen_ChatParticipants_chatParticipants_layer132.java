// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

final class TLGen_ChatParticipants_chatParticipants_layer132 extends TLGen_ChatParticipants_chatParticipants {
    public static final int constructor = 0x3f460fed;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        chat_id = stream.readInt32(exception);
        participants = Vector.deserialize(stream, TLRPC.ChatParticipant::TLdeserialize, exception);
        version = stream.readInt32(exception);
    }
}
