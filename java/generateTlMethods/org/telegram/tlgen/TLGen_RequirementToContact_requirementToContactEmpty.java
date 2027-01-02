// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_RequirementToContact_requirementToContactEmpty extends TLGen_RequirementToContact {
    public static final int constructor = 0x50a9839;

    @Override
    public String getName() {
        return "requirementToContactEmpty";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
