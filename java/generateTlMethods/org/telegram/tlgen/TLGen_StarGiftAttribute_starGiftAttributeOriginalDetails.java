// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public class TLGen_StarGiftAttribute_starGiftAttributeOriginalDetails extends TLGen_StarGiftAttribute {
    public static final int constructor = 0xe0bff26c;

    public int flags;
    public TLGen_Peer sender_id;
    public TLGen_Peer recipient_id;
    public int date;
    public TLRPC.TL_textWithEntities message;

    @Override
    public String getName() {
        return "starGiftAttributeOriginalDetails";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            sender_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        recipient_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        date = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_1)) {
            message = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, sender_id != null);
        flags = setFlag(flags, FLAG_1, message != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            sender_id.serializeToStream(stream);
        }
        recipient_id.serializeToStream(stream);
        stream.writeInt32(date);
        if (hasFlag(flags, FLAG_1)) {
            message.serializeToStream(stream);
        }
    }
}
