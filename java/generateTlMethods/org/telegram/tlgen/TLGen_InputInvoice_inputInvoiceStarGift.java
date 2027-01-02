// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_InputInvoice_inputInvoiceStarGift extends TLGen_InputInvoice {
    public static final int constructor = 0xe8625e92;

    public int flags;
    public boolean hide_name;
    public boolean include_upgrade;
    public TLGen_InputPeer peer;
    public long gift_id;
    public TLRPC.TL_textWithEntities message;

    @Override
    public String getName() {
        return "inputInvoiceStarGift";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        hide_name = hasFlag(flags, FLAG_0);
        include_upgrade = hasFlag(flags, FLAG_2);
        peer = TLGen_InputPeer.TLdeserialize(stream, stream.readInt32(exception), exception);
        gift_id = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_1)) {
            message = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, hide_name);
        flags = setFlag(flags, FLAG_2, include_upgrade);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt64(gift_id);
        if (hasFlag(flags, FLAG_1)) {
            message.serializeToStream(stream);
        }
    }
}
