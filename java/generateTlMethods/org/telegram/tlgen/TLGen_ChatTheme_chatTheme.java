// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChatTheme_chatTheme extends TLGen_ChatTheme {
    public static final int constructor = 0xc3dffc04;

    public String emoticon;

    @Override
    public String getName() {
        return "chatTheme";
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
