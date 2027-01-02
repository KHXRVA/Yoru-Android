// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_SearchResultsCalendarPeriod extends TLObject {
    public static final int constructor = 0xc9b0539f;

    public int date;
    public int min_msg_id;
    public int max_msg_id;
    public int count;

    public static TLGen_SearchResultsCalendarPeriod TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_SearchResultsCalendarPeriod result = TLGen_SearchResultsCalendarPeriod.constructor != constructor ? null : new TLGen_SearchResultsCalendarPeriod();
        return TLdeserialize("searchResultsCalendarPeriod", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "searchResultsCalendarPeriod";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        date = stream.readInt32(exception);
        min_msg_id = stream.readInt32(exception);
        max_msg_id = stream.readInt32(exception);
        count = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(date);
        stream.writeInt32(min_msg_id);
        stream.writeInt32(max_msg_id);
        stream.writeInt32(count);
    }
}
