// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_SearchResultsPosition extends TLObject {
    public static final int constructor = 0x7f648b67;

    public int msg_id;
    public int date;
    public int offset;

    public static TLGen_SearchResultsPosition TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_SearchResultsPosition result = TLGen_SearchResultsPosition.constructor != constructor ? null : new TLGen_SearchResultsPosition();
        return TLdeserialize("searchResultPosition", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "searchResultPosition";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        msg_id = stream.readInt32(exception);
        date = stream.readInt32(exception);
        offset = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(msg_id);
        stream.writeInt32(date);
        stream.writeInt32(offset);
    }
}
