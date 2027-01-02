// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_InputInvoice_inputInvoicePremiumGiftStars extends TLGen_InputInvoice {
    public static final int constructor = 0xdabab2ef;

    public int flags;
    public TLGen_InputUser user_id;
    public int months;
    public TLRPC.TL_textWithEntities message;

    @Override
    public String getName() {
        return "inputInvoicePremiumGiftStars";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        user_id = TLGen_InputUser.TLdeserialize(stream, stream.readInt32(exception), exception);
        months = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            message = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        user_id.serializeToStream(stream);
        stream.writeInt32(months);
        if (hasFlag(flags, FLAG_0)) {
            message.serializeToStream(stream);
        }
    }
}
