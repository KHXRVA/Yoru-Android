// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_stickers_suggestShortName extends TLMethod<TLGen_stickers_SuggestedShortName> {
    public static final int constructor = 0x4dafc503;

    public String title;

    @Override
    public String getName() {
        return "stickers.suggestShortName";
    }

    @Override
    public TLGen_stickers_SuggestedShortName deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_stickers_SuggestedShortName.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(title);
    }
}
