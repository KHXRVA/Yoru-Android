// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_InputPhoneCall extends TLObject {
    public static final int constructor = 0x1e36fded;

    public long id;
    public long access_hash;

    public static TLGen_InputPhoneCall TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_InputPhoneCall result = TLGen_InputPhoneCall.constructor != constructor ? null : new TLGen_InputPhoneCall();
        return TLdeserialize("inputPhoneCall", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "inputPhoneCall";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt64(exception);
        access_hash = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(id);
        stream.writeInt64(access_hash);
    }
}
