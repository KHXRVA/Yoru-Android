// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public class TLGen_chatlists_ChatlistInvite_chatlistInvite extends TLGen_chatlists_ChatlistInvite {
    public static final int constructor = 0xf10ece2f;

    public int flags;
    public boolean title_noanimate;
    public TLRPC.TL_textWithEntities title = new TLRPC.TL_textWithEntities();
    public String emoticon;
    public ArrayList<TLGen_Peer> peers = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    @Override
    public String getName() {
        return "chatlists.chatlistInvite";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        title_noanimate = hasFlag(flags, FLAG_1);
        title = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_0)) {
            emoticon = stream.readString(exception);
        }
        peers = Vector.deserialize(stream, TLGen_Peer::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, title_noanimate);
        stream.writeInt32(flags);
        title.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(emoticon);
        }
        Vector.serialize(stream, peers);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
