// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputChatTheme_inputChatThemeUniqueGift extends TLGen_InputChatTheme {
    public static final int constructor = 0x87e5dfe4;

    public String slug;

    @Override
    public String getName() {
        return "inputChatThemeUniqueGift";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        slug = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(slug);
    }
}
