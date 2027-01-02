// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_exportChatInvite extends TLMethod<TLGen_ExportedChatInvite> {
    public static final int constructor = 0xa455de90;

    public int flags;
    public boolean legacy_revoke_permanent;
    public boolean request_needed;
    public TLGen_InputPeer peer;
    public int expire_date;
    public int usage_limit;
    public String title;
    public TLGen_StarsSubscriptionPricing subscription_pricing;

    @Override
    public String getName() {
        return "messages.exportChatInvite";
    }

    @Override
    public TLGen_ExportedChatInvite deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_ExportedChatInvite.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, legacy_revoke_permanent);
        flags = setFlag(flags, FLAG_3, request_needed);
        flags = setFlag(flags, FLAG_4, title != null);
        flags = setFlag(flags, FLAG_5, subscription_pricing != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(expire_date);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(usage_limit);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeString(title);
        }
        if (hasFlag(flags, FLAG_5)) {
            subscription_pricing.serializeToStream(stream);
        }
    }
}
