// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_stickers_SuggestedShortName extends TLObject {
    public static final int constructor = 0x85fea03f;

    public String short_name;

    public static TLGen_stickers_SuggestedShortName TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_stickers_SuggestedShortName result = TLGen_stickers_SuggestedShortName.constructor != constructor ? null : new TLGen_stickers_SuggestedShortName();
        return TLdeserialize("stickers.suggestedShortName", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "stickers.suggestedShortName";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        short_name = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(short_name);
    }
}
