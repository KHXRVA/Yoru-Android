// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_wallet_TonConnectSessions extends TLObject {
    public static final int constructor = 0xe1f6896;

    public ArrayList<TLGen_TonConnectSession> sessions = new ArrayList<>();

    public static TLGen_wallet_TonConnectSessions TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_wallet_TonConnectSessions result = TLGen_wallet_TonConnectSessions.constructor != constructor ? null : new TLGen_wallet_TonConnectSessions();
        return TLdeserialize("wallet.tonConnectSessions", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "wallet.tonConnectSessions";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        sessions = Vector.deserialize(stream, TLGen_TonConnectSession::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, sessions);
    }
}
