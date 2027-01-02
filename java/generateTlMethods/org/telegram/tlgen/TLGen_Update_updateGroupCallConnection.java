// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateGroupCallConnection extends TLGen_Update {
    public static final int constructor = 0xb783982;

    private int flags;
    public boolean presentation;
    public TLGen_DataJSON params;

    @Override
    public String getName() {
        return "updateGroupCallConnection";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        presentation = hasFlag(flags, FLAG_0);
        params = TLGen_DataJSON.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, presentation);
        stream.writeInt32(flags);
        params.serializeToStream(stream);
    }
}
