// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputPrivacyRule_inputPrivacyValueAllowCloseFriends extends TLGen_InputPrivacyRule {
    public static final int constructor = 0x2f453e49;

    @Override
    public String getName() {
        return "inputPrivacyValueAllowCloseFriends";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
