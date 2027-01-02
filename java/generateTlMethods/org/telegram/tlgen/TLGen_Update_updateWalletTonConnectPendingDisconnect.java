// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Update_updateWalletTonConnectPendingDisconnect extends TLGen_Update {
    public static final int constructor = 0xd1ee8199;

    public ArrayList<Long> session_ids = new ArrayList<>();

    @Override
    public String getName() {
        return "updateWalletTonConnectPendingDisconnect";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        session_ids = Vector.deserializeLong(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serializeLong(stream, session_ids);
    }
}
