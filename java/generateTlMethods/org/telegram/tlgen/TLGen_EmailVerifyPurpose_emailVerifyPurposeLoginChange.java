// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_EmailVerifyPurpose_emailVerifyPurposeLoginChange extends TLGen_EmailVerifyPurpose {
    public static final int constructor = 0x527d22eb;

    @Override
    public String getName() {
        return "emailVerifyPurposeLoginChange";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
