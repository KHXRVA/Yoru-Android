// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateForYouSettings extends TLGen_Update {
    public static final int constructor = 0xb61725ae;

    public TLGen_FeedSettings settings;

    @Override
    public String getName() {
        return "updateForYouSettings";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        settings = TLGen_FeedSettings.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        settings.serializeToStream(stream);
    }
}
