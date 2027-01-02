// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputInvoice_inputInvoiceStarGiftTransfer extends TLGen_InputInvoice {
    public static final int constructor = 0x4a5f5bd9;

    public TLGen_InputSavedStarGift stargift;
    public TLGen_InputPeer to_id;

    @Override
    public String getName() {
        return "inputInvoiceStarGiftTransfer";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        stargift = TLGen_InputSavedStarGift.TLdeserialize(stream, stream.readInt32(exception), exception);
        to_id = TLGen_InputPeer.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stargift.serializeToStream(stream);
        to_id.serializeToStream(stream);
    }
}
