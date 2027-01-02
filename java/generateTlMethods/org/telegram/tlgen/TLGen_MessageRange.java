// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_MessageRange extends TLObject {
    public static final int constructor = 0xae30253;

    public int min_id;
    public int max_id;

    public static TLGen_MessageRange TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_MessageRange result = TLGen_MessageRange.constructor != constructor ? null : new TLGen_MessageRange();
        return TLdeserialize("messageRange", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messageRange";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        min_id = stream.readInt32(exception);
        max_id = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(min_id);
        stream.writeInt32(max_id);
    }
}
