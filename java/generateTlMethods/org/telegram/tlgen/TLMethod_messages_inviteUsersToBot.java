// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_inviteUsersToBot extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x1db7effb;

    public TLGen_InputUser bot;
    public ArrayList<TLGen_InputUser> users = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.inviteUsersToBot";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        bot.serializeToStream(stream);
        Vector.serialize(stream, users);
    }
}
