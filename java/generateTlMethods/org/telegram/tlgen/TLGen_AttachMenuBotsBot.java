// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_AttachMenuBotsBot extends TLObject {
    public static final int constructor = 0x93bf667f;

    public TLGen_AttachMenuBot bot;
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_AttachMenuBotsBot TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_AttachMenuBotsBot result = TLGen_AttachMenuBotsBot.constructor != constructor ? null : new TLGen_AttachMenuBotsBot();
        return TLdeserialize("attachMenuBotsBot", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "attachMenuBotsBot";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        bot = TLGen_AttachMenuBot.TLdeserialize(stream, stream.readInt32(exception), exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        bot.serializeToStream(stream);
        Vector.serialize(stream, users);
    }
}
