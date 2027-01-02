// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_RequirementToContact extends TLObject {
    public static TLGen_RequirementToContact TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("RequirementToContact", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_RequirementToContact fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_RequirementToContact_requirementToContactEmpty.constructor:
                return new TLGen_RequirementToContact_requirementToContactEmpty();
            case TLGen_RequirementToContact_requirementToContactPaidMessages.constructor:
                return new TLGen_RequirementToContact_requirementToContactPaidMessages();
            case TLGen_RequirementToContact_requirementToContactPremium.constructor:
                return new TLGen_RequirementToContact_requirementToContactPremium();
        }
        return null;
    }
}
