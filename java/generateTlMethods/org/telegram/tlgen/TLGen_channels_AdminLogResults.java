// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_channels_AdminLogResults extends TLObject {
    public static final int constructor = 0xed8af74d;

    public ArrayList<TLGen_ChannelAdminLogEvent> events = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_channels_AdminLogResults TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_channels_AdminLogResults result = TLGen_channels_AdminLogResults.constructor != constructor ? null : new TLGen_channels_AdminLogResults();
        return TLdeserialize("channels.adminLogResults", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "channels.adminLogResults";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        events = Vector.deserialize(stream, TLGen_ChannelAdminLogEvent::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, events);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
