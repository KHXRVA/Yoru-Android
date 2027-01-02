// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_PrivacyRule_privacyValueDisallowAll extends TLGen_PrivacyRule {
    public static final int constructor = 0x8b73e763;

    @Override
    public String getName() {
        return "privacyValueDisallowAll";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
