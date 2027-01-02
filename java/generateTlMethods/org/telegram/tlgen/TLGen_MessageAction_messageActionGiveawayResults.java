// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_MessageAction_messageActionGiveawayResults extends TLGen_MessageAction {
    public static final int constructor = 0x87e2f155;

    public boolean stars;
    public int winners_count;
    public int unclaimed_count;

    @Override
    public String getName() {
        return "messageActionGiveawayResults";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        stars = hasFlag(flags, FLAG_0);
        winners_count = stream.readInt32(exception);
        unclaimed_count = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, stars);
        stream.writeInt32(flags);
        stream.writeInt32(winners_count);
        stream.writeInt32(unclaimed_count);
    }
}
