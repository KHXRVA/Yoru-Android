// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_EmojiURL extends TLObject {
    public static final int constructor = 0xa575739d;

    public String url;

    public static TLGen_EmojiURL TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_EmojiURL result = TLGen_EmojiURL.constructor != constructor ? null : new TLGen_EmojiURL();
        return TLdeserialize("emojiURL", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "emojiURL";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        url = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(url);
    }
}
