// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_account_ResolvedBusinessChatLinks extends TLObject {
    public static final int constructor = 0x9a23af21;

    private int flags;
    public TLGen_Peer peer;
    public String message;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_account_ResolvedBusinessChatLinks TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_account_ResolvedBusinessChatLinks result = TLGen_account_ResolvedBusinessChatLinks.constructor != constructor ? null : new TLGen_account_ResolvedBusinessChatLinks();
        return TLdeserialize("account.resolvedBusinessChatLinks", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "account.resolvedBusinessChatLinks";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        message = stream.readString(exception);
        if (hasFlag(flags, FLAG_0)) {
            entities = Vector.deserialize(stream, TLRPC.MessageEntity::TLdeserialize, exception);
        }
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeString(message);
        if (hasFlag(flags, FLAG_0)) {
            Vector.serialize(stream, entities);
        }
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
