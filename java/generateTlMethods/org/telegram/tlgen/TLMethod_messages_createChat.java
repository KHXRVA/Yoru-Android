// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_createChat extends TLMethod<TLGen_messages_InvitedUsers> {
    public static final int constructor = 0x92ceddd4;

    public int flags;
    public ArrayList<TLGen_InputUser> users = new ArrayList<>();
    public String title;
    public int ttl_period;

    @Override
    public String getName() {
        return "messages.createChat";
    }

    @Override
    public TLGen_messages_InvitedUsers deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_InvitedUsers.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        Vector.serialize(stream, users);
        stream.writeString(title);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(ttl_period);
        }
    }
}
