// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputInvoice_inputInvoiceStarGiftUpgrade extends TLGen_InputInvoice {
    public static final int constructor = 0x4d818d5d;

    private int flags;
    public boolean keep_original_details;
    public TLGen_InputSavedStarGift stargift;

    @Override
    public String getName() {
        return "inputInvoiceStarGiftUpgrade";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        keep_original_details = hasFlag(flags, FLAG_0);
        stargift = TLGen_InputSavedStarGift.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, keep_original_details);
        stream.writeInt32(flags);
        stargift.serializeToStream(stream);
    }
}
