// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getChatInviteImporters extends TLMethod<TLGen_messages_ChatInviteImporters> {
    public static final int constructor = 0xdf04dd4e;

    private int flags;
    public boolean requested;
    public boolean subscription_expired;
    public TLGen_InputPeer peer;
    public String link;
    public String q;
    public int offset_date;
    public TLGen_InputUser offset_user;
    public int limit;

    @Override
    public String getName() {
        return "messages.getChatInviteImporters";
    }

    @Override
    public TLGen_messages_ChatInviteImporters deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_ChatInviteImporters.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, requested);
        flags = setFlag(flags, FLAG_3, subscription_expired);
        flags = setFlag(flags, FLAG_1, link != null);
        flags = setFlag(flags, FLAG_2, q != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(link);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(q);
        }
        stream.writeInt32(offset_date);
        offset_user.serializeToStream(stream);
        stream.writeInt32(limit);
    }
}
