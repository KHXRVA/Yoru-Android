// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_account_BusinessChatLinks extends TLObject {
    public static final int constructor = 0xec43a2d1;

    public ArrayList<TLGen_BusinessChatLink> links = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_account_BusinessChatLinks TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_account_BusinessChatLinks result = TLGen_account_BusinessChatLinks.constructor != constructor ? null : new TLGen_account_BusinessChatLinks();
        return TLdeserialize("account.businessChatLinks", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "account.businessChatLinks";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        links = Vector.deserialize(stream, TLGen_BusinessChatLink::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, links);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
