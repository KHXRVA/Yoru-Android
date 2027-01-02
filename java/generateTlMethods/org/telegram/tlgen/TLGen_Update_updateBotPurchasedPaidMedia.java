// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateBotPurchasedPaidMedia extends TLGen_Update {
    public static final int constructor = 0x283bd312;

    public long user_id;
    public String payload;
    public int qts;

    @Override
    public String getName() {
        return "updateBotPurchasedPaidMedia";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        user_id = stream.readInt64(exception);
        payload = stream.readString(exception);
        qts = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(user_id);
        stream.writeString(payload);
        stream.writeInt32(qts);
    }
}
