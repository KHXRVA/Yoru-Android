// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_RequirementToContact_requirementToContactPremium extends TLGen_RequirementToContact {
    public static final int constructor = 0xe581e4e9;

    @Override
    public String getName() {
        return "requirementToContactPremium";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
