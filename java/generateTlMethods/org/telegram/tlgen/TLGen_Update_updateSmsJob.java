// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateSmsJob extends TLGen_Update {
    public static final int constructor = 0xf16269d4;

    public String job_id;

    @Override
    public String getName() {
        return "updateSmsJob";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        job_id = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(job_id);
    }
}
