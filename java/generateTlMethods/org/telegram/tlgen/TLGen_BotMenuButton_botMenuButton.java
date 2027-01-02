// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_BotMenuButton_botMenuButton extends TLGen_BotMenuButton {
    public static final int constructor = 0xc7b57ce6;

    public String text;
    public String url;

    @Override
    public String getName() {
        return "botMenuButton";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        text = stream.readString(exception);
        url = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(text);
        stream.writeString(url);
    }
}
