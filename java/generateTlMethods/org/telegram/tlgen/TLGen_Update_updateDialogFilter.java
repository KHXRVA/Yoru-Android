// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateDialogFilter extends TLGen_Update {
    public static final int constructor = 0x26ffde7d;

    private int flags;
    public int id;
    public TLGen_DialogFilter filter;

    @Override
    public String getName() {
        return "updateDialogFilter";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        id = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            filter = TLGen_DialogFilter.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, filter != null);
        stream.writeInt32(flags);
        stream.writeInt32(id);
        if (hasFlag(flags, FLAG_0)) {
            filter.serializeToStream(stream);
        }
    }
}
