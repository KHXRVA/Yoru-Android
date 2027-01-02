// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_WidgetQueryType_widgetQueryTypeSentTransaction extends TLGen_WidgetQueryType {
    public static final int constructor = 0xff3b33b4;

    public TLGen_UserWallet wallet;
    public String msg_hash;

    @Override
    public String getName() {
        return "widgetQueryTypeSentTransaction";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        wallet = TLGen_UserWallet.TLdeserialize(stream, stream.readInt32(exception), exception);
        msg_hash = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        wallet.serializeToStream(stream);
        stream.writeString(msg_hash);
    }
}
