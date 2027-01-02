// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_WidgetQueryType_widgetQueryTypeSignData extends TLGen_WidgetQueryType {
    public static final int constructor = 0x192047dc;

    public TLGen_UserWallet wallet;
    public TLGen_DataJSON sign_data;

    @Override
    public String getName() {
        return "widgetQueryTypeSignData";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        wallet = TLGen_UserWallet.TLdeserialize(stream, stream.readInt32(exception), exception);
        sign_data = TLGen_DataJSON.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        wallet.serializeToStream(stream);
        sign_data.serializeToStream(stream);
    }
}
