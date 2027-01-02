// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLParseException;

public enum TLGen_auth_CodeType implements TLEnum {
    codeTypeCall(0x741cd3e3),
    codeTypeFlashCall(0x226ccefb),
    codeTypeFragmentSms(0x6ed998c),
    codeTypeMissedCall(0xd61ad6ee),
    codeTypeSms(0x72a3158c);

    private final int constructor;

    TLGen_auth_CodeType(int constructor) {
        this.constructor = constructor;
    }

    public static TLGen_auth_CodeType TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_auth_CodeType result = fromConstructor(constructor);
        if (result == null) {
            TLParseException.doThrowOrLog(stream, "auth.CodeType", constructor, exception);
        }
        return result;
    }

    private static TLGen_auth_CodeType fromConstructor(int constructor) {
        switch (constructor) {
            case 0x741cd3e3:
                return codeTypeCall;
            case 0x226ccefb:
                return codeTypeFlashCall;
            case 0x6ed998c:
                return codeTypeFragmentSms;
            case 0xd61ad6ee:
                return codeTypeMissedCall;
            case 0x72a3158c:
                return codeTypeSms;
        }
        return null;
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
