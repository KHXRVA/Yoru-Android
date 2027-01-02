// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_Null extends TLObject {
    public static final int constructor = 0x56730bcc;

    public static TLGen_Null TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_Null result = TLGen_Null.constructor != constructor ? null : new TLGen_Null();
        return TLdeserialize("null", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "null";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
