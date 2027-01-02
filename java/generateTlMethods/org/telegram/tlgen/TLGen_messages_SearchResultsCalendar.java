// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_SearchResultsCalendar extends TLObject {
    public static final int constructor = 0x147ee23c;

    private int flags;
    public boolean inexact;
    public int count;
    public int min_date;
    public int min_msg_id;
    public int offset_id_offset;
    public ArrayList<TLGen_SearchResultsCalendarPeriod> periods = new ArrayList<>();
    public ArrayList<TLRPC.Message> messages = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_messages_SearchResultsCalendar TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_SearchResultsCalendar result = TLGen_messages_SearchResultsCalendar.constructor != constructor ? null : new TLGen_messages_SearchResultsCalendar();
        return TLdeserialize("messages.searchResultsCalendar", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.searchResultsCalendar";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        inexact = hasFlag(flags, FLAG_0);
        count = stream.readInt32(exception);
        min_date = stream.readInt32(exception);
        min_msg_id = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_1)) {
            offset_id_offset = stream.readInt32(exception);
        }
        periods = Vector.deserialize(stream, TLGen_SearchResultsCalendarPeriod::TLdeserialize, exception);
        messages = Vector.deserialize(stream, TLRPC.Message::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, inexact);
        stream.writeInt32(flags);
        stream.writeInt32(count);
        stream.writeInt32(min_date);
        stream.writeInt32(min_msg_id);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(offset_id_offset);
        }
        Vector.serialize(stream, periods);
        Vector.serialize(stream, messages);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
