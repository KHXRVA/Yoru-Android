// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputPrivacyRule_inputPrivacyValueAllowAll extends TLGen_InputPrivacyRule {
    public static final int constructor = 0x184b35ce;

    @Override
    public String getName() {
        return "inputPrivacyValueAllowAll";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
