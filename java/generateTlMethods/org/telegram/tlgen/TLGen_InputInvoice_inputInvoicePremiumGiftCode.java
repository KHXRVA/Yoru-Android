// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputInvoice_inputInvoicePremiumGiftCode extends TLGen_InputInvoice {
    public static final int constructor = 0x98986c0d;

    public TLGen_InputStorePaymentPurpose purpose;
    public TLGen_PremiumGiftCodeOption option;

    @Override
    public String getName() {
        return "inputInvoicePremiumGiftCode";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        purpose = TLGen_InputStorePaymentPurpose.TLdeserialize(stream, stream.readInt32(exception), exception);
        option = TLGen_PremiumGiftCodeOption.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        purpose.serializeToStream(stream);
        option.serializeToStream(stream);
    }
}
