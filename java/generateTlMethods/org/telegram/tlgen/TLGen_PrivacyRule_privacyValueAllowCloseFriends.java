// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_PrivacyRule_privacyValueAllowCloseFriends extends TLGen_PrivacyRule {
    public static final int constructor = 0xf7e8d89b;

    @Override
    public String getName() {
        return "privacyValueAllowCloseFriends";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
