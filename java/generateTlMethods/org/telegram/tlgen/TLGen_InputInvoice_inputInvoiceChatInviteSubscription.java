// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputInvoice_inputInvoiceChatInviteSubscription extends TLGen_InputInvoice {
    public static final int constructor = 0x34e793f1;

    public String hash;

    @Override
    public String getName() {
        return "inputInvoiceChatInviteSubscription";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        hash = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(hash);
    }
}
