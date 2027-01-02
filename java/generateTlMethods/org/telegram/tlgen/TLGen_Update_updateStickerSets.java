// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateStickerSets extends TLGen_Update {
    public static final int constructor = 0x31c24808;

    private int flags;
    public boolean masks;
    public boolean emojis;

    @Override
    public String getName() {
        return "updateStickerSets";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        masks = hasFlag(flags, FLAG_0);
        emojis = hasFlag(flags, FLAG_1);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, masks);
        flags = setFlag(flags, FLAG_1, emojis);
        stream.writeInt32(flags);
    }
}
