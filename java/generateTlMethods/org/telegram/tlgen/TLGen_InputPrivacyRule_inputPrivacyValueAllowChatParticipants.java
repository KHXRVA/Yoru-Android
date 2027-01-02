// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_InputPrivacyRule_inputPrivacyValueAllowChatParticipants extends TLGen_InputPrivacyRule {
    public static final int constructor = 0x840649cf;

    public ArrayList<Long> chats = new ArrayList<>();

    @Override
    public String getName() {
        return "inputPrivacyValueAllowChatParticipants";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        chats = Vector.deserializeLong(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serializeLong(stream, chats);
    }
}
