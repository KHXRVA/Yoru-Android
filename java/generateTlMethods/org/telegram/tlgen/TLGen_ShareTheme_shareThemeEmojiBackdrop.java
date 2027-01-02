// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_ShareTheme_shareThemeEmojiBackdrop extends TLGen_ShareTheme {
    public static final int constructor = 0x64b334e1;

    public int flags;
    public int backdrop_id;
    public ArrayList<TLRPC.Reaction> emojis = new ArrayList<>();

    @Override
    public String getName() {
        return "shareThemeEmojiBackdrop";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            backdrop_id = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            emojis = Vector.deserialize(stream, TLRPC.Reaction::TLdeserialize, exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(backdrop_id);
        }
        if (hasFlag(flags, FLAG_1)) {
            Vector.serialize(stream, emojis);
        }
    }
}
