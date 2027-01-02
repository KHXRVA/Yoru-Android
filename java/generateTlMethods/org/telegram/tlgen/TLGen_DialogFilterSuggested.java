// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_DialogFilterSuggested extends TLObject {
    public static final int constructor = 0x77744d4a;

    public TLGen_DialogFilter filter;
    public String description;

    public static TLGen_DialogFilterSuggested TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_DialogFilterSuggested result = TLGen_DialogFilterSuggested.constructor != constructor ? null : new TLGen_DialogFilterSuggested();
        return TLdeserialize("dialogFilterSuggested", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "dialogFilterSuggested";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        filter = TLGen_DialogFilter.TLdeserialize(stream, stream.readInt32(exception), exception);
        description = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        filter.serializeToStream(stream);
        stream.writeString(description);
    }
}
