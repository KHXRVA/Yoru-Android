// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_account_ChatThemes_chatThemes extends TLGen_account_ChatThemes {
    public static final int constructor = 0xbe098173;

    private int flags;
    public long hash;
    public ArrayList<TLGen_ChatTheme> themes = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();
    public String next_offset;

    @Override
    public String getName() {
        return "account.chatThemes";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        hash = stream.readInt64(exception);
        themes = Vector.deserialize(stream, TLGen_ChatTheme::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_0)) {
            next_offset = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, next_offset != null);
        stream.writeInt32(flags);
        stream.writeInt64(hash);
        Vector.serialize(stream, themes);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(next_offset);
        }
    }
}
