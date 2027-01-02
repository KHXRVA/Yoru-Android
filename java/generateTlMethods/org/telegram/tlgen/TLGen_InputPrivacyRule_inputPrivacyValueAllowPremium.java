// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputPrivacyRule_inputPrivacyValueAllowPremium extends TLGen_InputPrivacyRule {
    public static final int constructor = 0x77cdc9f1;

    @Override
    public String getName() {
        return "inputPrivacyValueAllowPremium";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
