// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_wallet_TonConnectPending extends TLObject {
    public static final int constructor = 0x85c0f124;

    public TLGen_TonConnectSession session;
    public ArrayList<TLGen_TonConnectRequest> requests = new ArrayList<>();

    public static TLGen_wallet_TonConnectPending TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_wallet_TonConnectPending result = TLGen_wallet_TonConnectPending.constructor != constructor ? null : new TLGen_wallet_TonConnectPending();
        return TLdeserialize("wallet.tonConnectPending", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "wallet.tonConnectPending";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        session = TLGen_TonConnectSession.TLdeserialize(stream, stream.readInt32(exception), exception);
        requests = Vector.deserialize(stream, TLGen_TonConnectRequest::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        session.serializeToStream(stream);
        Vector.serialize(stream, requests);
    }
}
