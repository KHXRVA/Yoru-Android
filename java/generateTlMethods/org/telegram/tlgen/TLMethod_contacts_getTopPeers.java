// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_contacts_getTopPeers extends TLMethod<TLGen_contacts_TopPeers> {
    public static final int constructor = 0x973478b6;

    private int flags;
    public boolean correspondents;
    public boolean bots_pm;
    public boolean bots_inline;
    public boolean phone_calls;
    public boolean forward_users;
    public boolean forward_chats;
    public boolean groups;
    public boolean channels;
    public boolean bots_app;
    public boolean bots_guestchat;
    public int offset;
    public int limit;
    public long hash;

    @Override
    public String getName() {
        return "contacts.getTopPeers";
    }

    @Override
    public TLGen_contacts_TopPeers deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_contacts_TopPeers.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, correspondents);
        flags = setFlag(flags, FLAG_1, bots_pm);
        flags = setFlag(flags, FLAG_2, bots_inline);
        flags = setFlag(flags, FLAG_3, phone_calls);
        flags = setFlag(flags, FLAG_4, forward_users);
        flags = setFlag(flags, FLAG_5, forward_chats);
        flags = setFlag(flags, FLAG_10, groups);
        flags = setFlag(flags, FLAG_15, channels);
        flags = setFlag(flags, FLAG_16, bots_app);
        flags = setFlag(flags, FLAG_17, bots_guestchat);
        stream.writeInt32(flags);
        stream.writeInt32(offset);
        stream.writeInt32(limit);
        stream.writeInt64(hash);
    }
}
