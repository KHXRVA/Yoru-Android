// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_DialogFilters extends TLObject {
    public static final int constructor = 0x2ad93719;

    private int flags;
    public boolean tags_enabled;
    public ArrayList<TLGen_DialogFilter> filters = new ArrayList<>();

    public static TLGen_messages_DialogFilters TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_DialogFilters result = TLGen_messages_DialogFilters.constructor != constructor ? null : new TLGen_messages_DialogFilters();
        return TLdeserialize("messages.dialogFilters", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.dialogFilters";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        tags_enabled = hasFlag(flags, FLAG_0);
        filters = Vector.deserialize(stream, TLGen_DialogFilter::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, tags_enabled);
        stream.writeInt32(flags);
        Vector.serialize(stream, filters);
    }
}
