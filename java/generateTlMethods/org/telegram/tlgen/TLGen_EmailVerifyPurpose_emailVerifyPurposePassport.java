// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_EmailVerifyPurpose_emailVerifyPurposePassport extends TLGen_EmailVerifyPurpose {
    public static final int constructor = 0xbbf51685;

    @Override
    public String getName() {
        return "emailVerifyPurposePassport";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
