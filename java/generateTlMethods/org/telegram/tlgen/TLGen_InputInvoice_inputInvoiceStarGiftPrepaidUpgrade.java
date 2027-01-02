// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputInvoice_inputInvoiceStarGiftPrepaidUpgrade extends TLGen_InputInvoice {
    public static final int constructor = 0x9a0b48b8;

    public TLGen_InputPeer peer;
    public String hash;

    @Override
    public String getName() {
        return "inputInvoiceStarGiftPrepaidUpgrade";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_InputPeer.TLdeserialize(stream, stream.readInt32(exception), exception);
        hash = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeString(hash);
    }
}
