// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_MessageViews extends TLObject {
    public static final int constructor = 0xb6c4f543;

    public ArrayList<TLGen_MessageViews> views = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_messages_MessageViews TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_MessageViews result = TLGen_messages_MessageViews.constructor != constructor ? null : new TLGen_messages_MessageViews();
        return TLdeserialize("messages.messageViews", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.messageViews";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        views = Vector.deserialize(stream, TLGen_MessageViews::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, views);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
