// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_feed_InterestCategories_interestCategories extends TLGen_feed_InterestCategories {
    public static final int constructor = 0xecb62fa0;

    public ArrayList<TLGen_feed_InterestCategory> categories = new ArrayList<>();
    public ArrayList<Integer> selected = new ArrayList<>();

    @Override
    public String getName() {
        return "feed.interestCategories";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        categories = Vector.deserialize(stream, TLGen_feed_InterestCategory::TLdeserialize, exception);
        selected = Vector.deserializeInt(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, categories);
        Vector.serializeInt(stream, selected);
    }
}
