// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_stats_PublicForwards extends TLObject {
    public static final int constructor = 0x93037e20;

    private int flags;
    public int count;
    public ArrayList<TLGen_PublicForward> forwards = new ArrayList<>();
    public String next_offset;
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_stats_PublicForwards TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_stats_PublicForwards result = TLGen_stats_PublicForwards.constructor != constructor ? null : new TLGen_stats_PublicForwards();
        return TLdeserialize("stats.publicForwards", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "stats.publicForwards";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        count = stream.readInt32(exception);
        forwards = Vector.deserialize(stream, TLGen_PublicForward::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_0)) {
            next_offset = stream.readString(exception);
        }
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, next_offset != null);
        stream.writeInt32(flags);
        stream.writeInt32(count);
        Vector.serialize(stream, forwards);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(next_offset);
        }
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
