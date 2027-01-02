// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_StatsGroupTopPoster extends TLObject {
    public static final int constructor = 0x9d04af9b;

    public long user_id;
    public int messages;
    public int avg_chars;

    public static TLGen_StatsGroupTopPoster TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_StatsGroupTopPoster result = TLGen_StatsGroupTopPoster.constructor != constructor ? null : new TLGen_StatsGroupTopPoster();
        return TLdeserialize("statsGroupTopPoster", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "statsGroupTopPoster";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        user_id = stream.readInt64(exception);
        messages = stream.readInt32(exception);
        avg_chars = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(user_id);
        stream.writeInt32(messages);
        stream.writeInt32(avg_chars);
    }
}
