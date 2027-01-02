// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputPrivacyRule extends TLObject {
    public static TLGen_InputPrivacyRule TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputPrivacyRule", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputPrivacyRule fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputPrivacyRule_inputPrivacyValueAllowAll.constructor:
                return new TLGen_InputPrivacyRule_inputPrivacyValueAllowAll();
            case TLGen_InputPrivacyRule_inputPrivacyValueAllowBots.constructor:
                return new TLGen_InputPrivacyRule_inputPrivacyValueAllowBots();
            case TLGen_InputPrivacyRule_inputPrivacyValueAllowChatParticipants.constructor:
                return new TLGen_InputPrivacyRule_inputPrivacyValueAllowChatParticipants();
            case TLGen_InputPrivacyRule_inputPrivacyValueAllowCloseFriends.constructor:
                return new TLGen_InputPrivacyRule_inputPrivacyValueAllowCloseFriends();
            case TLGen_InputPrivacyRule_inputPrivacyValueAllowContacts.constructor:
                return new TLGen_InputPrivacyRule_inputPrivacyValueAllowContacts();
            case TLGen_InputPrivacyRule_inputPrivacyValueAllowPremium.constructor:
                return new TLGen_InputPrivacyRule_inputPrivacyValueAllowPremium();
            case TLGen_InputPrivacyRule_inputPrivacyValueAllowUsers.constructor:
                return new TLGen_InputPrivacyRule_inputPrivacyValueAllowUsers();
            case TLGen_InputPrivacyRule_inputPrivacyValueDisallowAll.constructor:
                return new TLGen_InputPrivacyRule_inputPrivacyValueDisallowAll();
            case TLGen_InputPrivacyRule_inputPrivacyValueDisallowBots.constructor:
                return new TLGen_InputPrivacyRule_inputPrivacyValueDisallowBots();
            case TLGen_InputPrivacyRule_inputPrivacyValueDisallowChatParticipants.constructor:
                return new TLGen_InputPrivacyRule_inputPrivacyValueDisallowChatParticipants();
            case TLGen_InputPrivacyRule_inputPrivacyValueDisallowContacts.constructor:
                return new TLGen_InputPrivacyRule_inputPrivacyValueDisallowContacts();
            case TLGen_InputPrivacyRule_inputPrivacyValueDisallowUsers.constructor:
                return new TLGen_InputPrivacyRule_inputPrivacyValueDisallowUsers();
        }
        return null;
    }
}
