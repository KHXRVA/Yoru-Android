// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_PrivacyRule_privacyValueDisallowBots extends TLGen_PrivacyRule {
    public static final int constructor = 0xf6a5f82f;

    @Override
    public String getName() {
        return "privacyValueDisallowBots";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
