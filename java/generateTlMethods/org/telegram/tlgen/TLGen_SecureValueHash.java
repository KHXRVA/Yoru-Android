// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_SecureValueHash extends TLObject {
    public static final int constructor = 0xed1ecdb0;

    public TLGen_SecureValueType type;
    public byte[] hash;

    public static TLGen_SecureValueHash TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_SecureValueHash result = TLGen_SecureValueHash.constructor != constructor ? null : new TLGen_SecureValueHash();
        return TLdeserialize("secureValueHash", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "secureValueHash";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        type = TLGen_SecureValueType.TLdeserialize(stream, stream.readInt32(exception), exception);
        hash = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        type.serializeToStream(stream);
        stream.writeByteArray(hash);
    }
}
