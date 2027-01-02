// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_SecureRequiredType_secureRequiredType extends TLGen_SecureRequiredType {
    public static final int constructor = 0x829d99da;

    private int flags;
    public boolean native_names;
    public boolean selfie_required;
    public boolean translation_required;
    public TLGen_SecureValueType type;

    @Override
    public String getName() {
        return "secureRequiredType";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        native_names = hasFlag(flags, FLAG_0);
        selfie_required = hasFlag(flags, FLAG_1);
        translation_required = hasFlag(flags, FLAG_2);
        type = TLGen_SecureValueType.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, native_names);
        flags = setFlag(flags, FLAG_1, selfie_required);
        flags = setFlag(flags, FLAG_2, translation_required);
        stream.writeInt32(flags);
        type.serializeToStream(stream);
    }
}
