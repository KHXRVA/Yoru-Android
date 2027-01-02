// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_payments_BankCardData extends TLObject {
    public static final int constructor = 0x3e24e573;

    public String title;
    public ArrayList<TLGen_BankCardOpenUrl> open_urls = new ArrayList<>();

    public static TLGen_payments_BankCardData TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_payments_BankCardData result = TLGen_payments_BankCardData.constructor != constructor ? null : new TLGen_payments_BankCardData();
        return TLdeserialize("payments.bankCardData", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "payments.bankCardData";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        title = stream.readString(exception);
        open_urls = Vector.deserialize(stream, TLGen_BankCardOpenUrl::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(title);
        Vector.serialize(stream, open_urls);
    }
}
