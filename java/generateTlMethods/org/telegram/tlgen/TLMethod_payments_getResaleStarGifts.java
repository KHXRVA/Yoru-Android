// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;

import java.util.ArrayList;

public final class TLMethod_payments_getResaleStarGifts extends TLMethod<TL_stars.resaleStarGifts> {
    public static final int constructor = 0x7a5fa236;

    public int flags;
    public boolean sort_by_price;
    public boolean sort_by_num;
    public boolean for_craft;
    public boolean stars_only;
    public boolean ton_only;
    public boolean fragment_only;
    public long attributes_hash;
    public long gift_id;
    public ArrayList<TLGen_StarGiftAttributeId> attributes = new ArrayList<>();
    public String offset;
    public int limit;

    @Override
    public String getName() {
        return "payments.getResaleStarGifts";
    }

    @Override
    public TL_stars.resaleStarGifts deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TL_stars.resaleStarGifts.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, sort_by_price);
        flags = setFlag(flags, FLAG_2, sort_by_num);
        flags = setFlag(flags, FLAG_4, for_craft);
        flags = setFlag(flags, FLAG_5, stars_only);
        flags = setFlag(flags, FLAG_6, ton_only);
        flags = setFlag(flags, FLAG_7, fragment_only);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt64(attributes_hash);
        }
        stream.writeInt64(gift_id);
        if (hasFlag(flags, FLAG_3)) {
            Vector.serialize(stream, attributes);
        }
        stream.writeString(offset);
        stream.writeInt32(limit);
    }
}
