// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_StarsSubscription_starsSubscription extends TLGen_StarsSubscription {
    public static final int constructor = 0x2e6eab1a;

    @Override
    public String getName() {
        return "starsSubscription";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        canceled = hasFlag(flags, FLAG_0);
        can_refulfill = hasFlag(flags, FLAG_1);
        missing_balance = hasFlag(flags, FLAG_2);
        bot_canceled = hasFlag(flags, FLAG_7);
        id = stream.readString(exception);
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        until_date = stream.readInt32(exception);
        pricing = TLGen_StarsSubscriptionPricing.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_3)) {
            chat_invite_hash = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            title = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_5)) {
            photo = TLGen_WebDocument.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_6)) {
            invoice_slug = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, canceled);
        flags = setFlag(flags, FLAG_1, can_refulfill);
        flags = setFlag(flags, FLAG_2, missing_balance);
        flags = setFlag(flags, FLAG_7, bot_canceled);
        stream.writeInt32(flags);
        stream.writeString(id);
        peer.serializeToStream(stream);
        stream.writeInt32(until_date);
        pricing.serializeToStream(stream);
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(chat_invite_hash);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeString(title);
        }
        if (hasFlag(flags, FLAG_5)) {
            photo.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_6)) {
            stream.writeString(invoice_slug);
        }
    }
}
