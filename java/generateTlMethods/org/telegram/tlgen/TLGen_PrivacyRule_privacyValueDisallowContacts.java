// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_PrivacyRule_privacyValueDisallowContacts extends TLGen_PrivacyRule {
    public static final int constructor = 0xf888fa1a;

    @Override
    public String getName() {
        return "privacyValueDisallowContacts";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
