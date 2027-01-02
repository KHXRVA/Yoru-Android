// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputPrivacyRule_inputPrivacyValueDisallowAll extends TLGen_InputPrivacyRule {
    public static final int constructor = 0xd66b66c9;

    @Override
    public String getName() {
        return "inputPrivacyValueDisallowAll";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
