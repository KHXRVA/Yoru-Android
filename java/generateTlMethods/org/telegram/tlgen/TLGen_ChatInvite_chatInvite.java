// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public class TLGen_ChatInvite_chatInvite extends TLGen_ChatInvite {
    public static final int constructor = 0x5c9d3702;

    public int flags;
    public boolean broadcast;
    public boolean isPublic;
    public TLGen_BotVerification bot_verification;

    @Override
    public String getName() {
        return "chatInvite";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        channel = hasFlag(flags, FLAG_0);
        broadcast = hasFlag(flags, FLAG_1);
        isPublic = hasFlag(flags, FLAG_2);
        megagroup = hasFlag(flags, FLAG_3);
        request_needed = hasFlag(flags, FLAG_6);
        verified = hasFlag(flags, FLAG_7);
        scam = hasFlag(flags, FLAG_8);
        fake = hasFlag(flags, FLAG_9);
        can_refulfill_subscription = hasFlag(flags, FLAG_11);
        title = stream.readString(exception);
        if (hasFlag(flags, FLAG_5)) {
            about = stream.readString(exception);
        }
        photo = TLRPC.Photo.TLdeserialize(stream, stream.readInt32(exception), exception);
        participants_count = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_4)) {
            participants = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
        }
        color = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_10)) {
            subscription_pricing = TLGen_StarsSubscriptionPricing.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_12)) {
            subscription_form_id = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_13)) {
            bot_verification = TLGen_BotVerification.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, channel);
        flags = setFlag(flags, FLAG_1, broadcast);
        flags = setFlag(flags, FLAG_2, isPublic);
        flags = setFlag(flags, FLAG_3, megagroup);
        flags = setFlag(flags, FLAG_6, request_needed);
        flags = setFlag(flags, FLAG_7, verified);
        flags = setFlag(flags, FLAG_8, scam);
        flags = setFlag(flags, FLAG_9, fake);
        flags = setFlag(flags, FLAG_11, can_refulfill_subscription);
        flags = setFlag(flags, FLAG_5, about != null);
        stream.writeInt32(flags);
        stream.writeString(title);
        if (hasFlag(flags, FLAG_5)) {
            stream.writeString(about);
        }
        photo.serializeToStream(stream);
        stream.writeInt32(participants_count);
        if (hasFlag(flags, FLAG_4)) {
            Vector.serialize(stream, participants);
        }
        stream.writeInt32(color);
        if (hasFlag(flags, FLAG_10)) {
            subscription_pricing.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_12)) {
            stream.writeInt64(subscription_form_id);
        }
        if (hasFlag(flags, FLAG_13)) {
            bot_verification.serializeToStream(stream);
        }
    }
}
