// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_ExportedChatInvite_chatInviteExported extends TLGen_ExportedChatInvite {
    public static final int constructor = 0xa22cbd96;

    @Override
    public String getName() {
        return "chatInviteExported";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        revoked = hasFlag(flags, FLAG_0);
        permanent = hasFlag(flags, FLAG_5);
        request_needed = hasFlag(flags, FLAG_6);
        link = stream.readString(exception);
        admin_id = stream.readInt64(exception);
        date = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_4)) {
            start_date = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            expire_date = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            usage_limit = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            usage = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_7)) {
            requested = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_10)) {
            subscription_expired = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_8)) {
            title = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_9)) {
            subscription_pricing = TLGen_StarsSubscriptionPricing.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, revoked);
        flags = setFlag(flags, FLAG_5, permanent);
        flags = setFlag(flags, FLAG_6, request_needed);
        stream.writeInt32(flags);
        stream.writeString(link);
        stream.writeInt64(admin_id);
        stream.writeInt32(date);
        if (hasFlag(flags, FLAG_4)) {
            stream.writeInt32(start_date);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(expire_date);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt32(usage_limit);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeInt32(usage);
        }
        if (hasFlag(flags, FLAG_7)) {
            stream.writeInt32(requested);
        }
        if (hasFlag(flags, FLAG_10)) {
            stream.writeInt32(subscription_expired);
        }
        if (hasFlag(flags, FLAG_8)) {
            stream.writeString(title);
        }
        if (hasFlag(flags, FLAG_9)) {
            subscription_pricing.serializeToStream(stream);
        }
    }
}
