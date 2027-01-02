// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_EmojiGameInfo_emojiGameDiceInfo extends TLGen_messages_EmojiGameInfo {
    public static final int constructor = 0x44e56023;

    private int flags;
    public String game_hash;
    public long prev_stake;
    public int current_streak;
    public ArrayList<Integer> params = new ArrayList<>();
    public int plays_left;

    @Override
    public String getName() {
        return "messages.emojiGameDiceInfo";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        game_hash = stream.readString(exception);
        prev_stake = stream.readInt64(exception);
        current_streak = stream.readInt32(exception);
        params = Vector.deserializeInt(stream, exception);
        if (hasFlag(flags, FLAG_0)) {
            plays_left = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeString(game_hash);
        stream.writeInt64(prev_stake);
        stream.writeInt32(current_streak);
        Vector.serializeInt(stream, params);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(plays_left);
        }
    }
}
