// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_help_RecentMeUrls extends TLObject {
    public static final int constructor = 0xe0310d7;

    public ArrayList<TLGen_RecentMeUrl> urls = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_help_RecentMeUrls TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_help_RecentMeUrls result = TLGen_help_RecentMeUrls.constructor != constructor ? null : new TLGen_help_RecentMeUrls();
        return TLdeserialize("help.recentMeUrls", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "help.recentMeUrls";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        urls = Vector.deserialize(stream, TLGen_RecentMeUrl::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, urls);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
