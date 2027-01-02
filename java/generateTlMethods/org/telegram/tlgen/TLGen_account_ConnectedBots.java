// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_account_ConnectedBots extends TLObject {
    public static final int constructor = 0x17d7f87b;

    public ArrayList<TLGen_ConnectedBot> connected_bots = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_account_ConnectedBots TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_account_ConnectedBots result = TLGen_account_ConnectedBots.constructor != constructor ? null : new TLGen_account_ConnectedBots();
        return TLdeserialize("account.connectedBots", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "account.connectedBots";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        connected_bots = Vector.deserialize(stream, TLGen_ConnectedBot::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, connected_bots);
        Vector.serialize(stream, users);
    }
}
