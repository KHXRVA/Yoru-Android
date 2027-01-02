// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_PrivacyRule_privacyValueAllowContacts extends TLGen_PrivacyRule {
    public static final int constructor = 0xfffe1bac;

    @Override
    public String getName() {
        return "privacyValueAllowContacts";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
