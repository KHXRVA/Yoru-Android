// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputPrivacyRule_inputPrivacyValueDisallowBots extends TLGen_InputPrivacyRule {
    public static final int constructor = 0xc4e57915;

    @Override
    public String getName() {
        return "inputPrivacyValueDisallowBots";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
