// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_stars;

public final class TLGen_MessageAction_messageActionSuggestedPostSuccess extends TLGen_MessageAction {
    public static final int constructor = 0x95ddcf69;

    public TL_stars.StarsAmount price;

    @Override
    public String getName() {
        return "messageActionSuggestedPostSuccess";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        price = TL_stars.StarsAmount.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        price.serializeToStream(stream);
    }
}
