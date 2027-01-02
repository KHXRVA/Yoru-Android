// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_InputInvoice_inputInvoiceStarGiftResale extends TLGen_InputInvoice {
    public static final int constructor = 0xe9b0c658;

    private int flags;
    public boolean ton;
    public boolean show_name;
    public String slug;
    public TLGen_InputPeer to_id;
    public TLRPC.TL_textWithEntities message;

    @Override
    public String getName() {
        return "inputInvoiceStarGiftResale";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        ton = hasFlag(flags, FLAG_0);
        show_name = hasFlag(flags, FLAG_2);
        slug = stream.readString(exception);
        to_id = TLGen_InputPeer.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_1)) {
            message = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, ton);
        flags = setFlag(flags, FLAG_2, show_name);
        flags = setFlag(flags, FLAG_1, message != null);
        stream.writeInt32(flags);
        stream.writeString(slug);
        to_id.serializeToStream(stream);
        if (hasFlag(flags, FLAG_1)) {
            message.serializeToStream(stream);
        }
    }
}
