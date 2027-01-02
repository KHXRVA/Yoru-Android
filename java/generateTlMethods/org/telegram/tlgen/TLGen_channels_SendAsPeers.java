// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_channels_SendAsPeers extends TLObject {
    public static final int constructor = 0xf496b0c6;

    public ArrayList<TLGen_SendAsPeer> peers = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_channels_SendAsPeers TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_channels_SendAsPeers result = TLGen_channels_SendAsPeers.constructor != constructor ? null : new TLGen_channels_SendAsPeers();
        return TLdeserialize("channels.sendAsPeers", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "channels.sendAsPeers";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peers = Vector.deserialize(stream, TLGen_SendAsPeer::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, peers);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
