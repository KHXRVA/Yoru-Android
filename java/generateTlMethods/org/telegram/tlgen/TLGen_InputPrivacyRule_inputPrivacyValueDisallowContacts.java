// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputPrivacyRule_inputPrivacyValueDisallowContacts extends TLGen_InputPrivacyRule {
    public static final int constructor = 0xba52007;

    @Override
    public String getName() {
        return "inputPrivacyValueDisallowContacts";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
