// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Update_updateBotCommands extends TLGen_Update {
    public static final int constructor = 0x4d712f2e;

    public TLGen_Peer peer;
    public long bot_id;
    public ArrayList<TLGen_BotCommand> commands = new ArrayList<>();

    @Override
    public String getName() {
        return "updateBotCommands";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        bot_id = stream.readInt64(exception);
        commands = Vector.deserialize(stream, TLGen_BotCommand::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt64(bot_id);
        Vector.serialize(stream, commands);
    }
}
