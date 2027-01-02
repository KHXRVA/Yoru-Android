// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

final class TLGen_MessageAction_messageActionStarGift_layer195 extends TLGen_MessageAction_messageActionStarGift {
    public static final int constructor = 0x8557637;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~(FLAG_5 | FLAG_8 | FLAG_9 | FLAG_10 | FLAG_11 | FLAG_12 | FLAG_13 | FLAG_14 | FLAG_15 | FLAG_16 | FLAG_17 | FLAG_18 | FLAG_19);
        name_hidden = hasFlag(flags, FLAG_0);
        saved = hasFlag(flags, FLAG_2);
        converted = hasFlag(flags, FLAG_3);
        gift = TL_stars.StarGift.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_1)) {
            message = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            convert_stars = stream.readInt64(exception);
        }
    }
}
