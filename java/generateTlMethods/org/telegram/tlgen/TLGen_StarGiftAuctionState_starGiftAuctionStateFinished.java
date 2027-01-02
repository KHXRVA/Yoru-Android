// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_StarGiftAuctionState_starGiftAuctionStateFinished extends TLGen_StarGiftAuctionState {
    public static final int constructor = 0x972dabbf;

    private int flags;
    public int start_date;
    public int end_date;
    public long average_price;
    public int listed_count;
    public int fragment_listed_count;
    public String fragment_listed_url;

    @Override
    public String getName() {
        return "starGiftAuctionStateFinished";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        start_date = stream.readInt32(exception);
        end_date = stream.readInt32(exception);
        average_price = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_0)) {
            listed_count = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            fragment_listed_count = stream.readInt32(exception);
            fragment_listed_url = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt32(start_date);
        stream.writeInt32(end_date);
        stream.writeInt64(average_price);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(listed_count);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(fragment_listed_count);
            stream.writeString(fragment_listed_url);
        }
    }
}
