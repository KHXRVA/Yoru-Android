// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLParseException;

public enum TLGen_Bool implements TLEnum {
    boolFalse(0xbc799737),
    boolTrue(0x997275b5);

    private final int constructor;

    TLGen_Bool(int constructor) {
        this.constructor = constructor;
    }

    public static TLGen_Bool TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_Bool result = fromConstructor(constructor);
        if (result == null) {
            TLParseException.doThrowOrLog(stream, "Bool", constructor, exception);
        }
        return result;
    }

    private static TLGen_Bool fromConstructor(int constructor) {
        switch (constructor) {
            case 0xbc799737:
                return boolFalse;
            case 0x997275b5:
                return boolTrue;
        }
        return null;
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
