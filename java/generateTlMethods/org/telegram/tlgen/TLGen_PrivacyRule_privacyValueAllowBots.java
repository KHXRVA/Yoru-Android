// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_PrivacyRule_privacyValueAllowBots extends TLGen_PrivacyRule {
    public static final int constructor = 0x21461b5d;

    @Override
    public String getName() {
        return "privacyValueAllowBots";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
