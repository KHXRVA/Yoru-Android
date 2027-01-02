// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_SearchResultsPositions extends TLObject {
    public static final int constructor = 0x53b22baf;

    public int count;
    public ArrayList<TLGen_SearchResultsPosition> positions = new ArrayList<>();

    public static TLGen_messages_SearchResultsPositions TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_SearchResultsPositions result = TLGen_messages_SearchResultsPositions.constructor != constructor ? null : new TLGen_messages_SearchResultsPositions();
        return TLdeserialize("messages.searchResultsPositions", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.searchResultsPositions";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        count = stream.readInt32(exception);
        positions = Vector.deserialize(stream, TLGen_SearchResultsPosition::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(count);
        Vector.serialize(stream, positions);
    }
}
