// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_FeedSourcesSettings extends TLObject {
    public static final int constructor = 0x13e71cbc;

    private int flags;
    public boolean exclude_archive;
    public ArrayList<Integer> filter_ids;

    public static TLGen_FeedSourcesSettings TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_FeedSourcesSettings result = TLGen_FeedSourcesSettings.constructor != constructor ? null : new TLGen_FeedSourcesSettings();
        return TLdeserialize("feedSourcesSettings", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "feedSourcesSettings";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        exclude_archive = hasFlag(flags, FLAG_0);
        if (hasFlag(flags, FLAG_1)) {
            filter_ids = Vector.deserializeInt(stream, exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, exclude_archive);
        flags = setFlag(flags, FLAG_1, filter_ids != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_1)) {
            Vector.serializeInt(stream, filter_ids);
        }
    }
}
