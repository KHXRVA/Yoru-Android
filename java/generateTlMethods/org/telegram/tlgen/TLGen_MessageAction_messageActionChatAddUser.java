// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

public class TLGen_MessageAction_messageActionChatAddUser extends TLGen_MessageAction {
    public static final int constructor = 0x15cefd00;

    @Override
    public String getName() {
        return "messageActionChatAddUser";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        users = Vector.deserializeLong(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serializeLong(stream, users);
    }
}
