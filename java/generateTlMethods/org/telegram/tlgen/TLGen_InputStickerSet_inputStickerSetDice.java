// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_InputStickerSet_inputStickerSetDice extends TLGen_InputStickerSet {
    public static final int constructor = 0xe67f520e;

    public String emoticon;

    @Override
    public String getName() {
        return "inputStickerSetDice";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        emoticon = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(emoticon);
    }
}
