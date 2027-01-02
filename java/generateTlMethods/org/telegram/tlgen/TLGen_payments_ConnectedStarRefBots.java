// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_payments_ConnectedStarRefBots extends TLObject {
    public static final int constructor = 0x98d5ea1d;

    public int count;
    public ArrayList<TLGen_ConnectedBotStarRef> connected_bots = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_payments_ConnectedStarRefBots TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_payments_ConnectedStarRefBots result = TLGen_payments_ConnectedStarRefBots.constructor != constructor ? null : new TLGen_payments_ConnectedStarRefBots();
        return TLdeserialize("payments.connectedStarRefBots", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "payments.connectedStarRefBots";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        count = stream.readInt32(exception);
        connected_bots = Vector.deserialize(stream, TLGen_ConnectedBotStarRef::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(count);
        Vector.serialize(stream, connected_bots);
        Vector.serialize(stream, users);
    }
}
