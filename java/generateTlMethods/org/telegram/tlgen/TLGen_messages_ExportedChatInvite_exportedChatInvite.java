// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_ExportedChatInvite_exportedChatInvite extends TLGen_messages_ExportedChatInvite {
    public static final int constructor = 0x1871be50;

    public TLGen_ExportedChatInvite invite;
    public ArrayList<TLGen_User> users = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.exportedChatInvite";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        invite = TLGen_ExportedChatInvite.TLdeserialize(stream, stream.readInt32(exception), exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        invite.serializeToStream(stream);
        Vector.serialize(stream, users);
    }
}
