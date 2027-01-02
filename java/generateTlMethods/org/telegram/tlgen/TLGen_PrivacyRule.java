// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_PrivacyRule extends TLObject {
    public static TLGen_PrivacyRule TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("PrivacyRule", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_PrivacyRule fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_PrivacyRule_privacyValueAllowAll.constructor:
                return new TLGen_PrivacyRule_privacyValueAllowAll();
            case TLGen_PrivacyRule_privacyValueAllowBots.constructor:
                return new TLGen_PrivacyRule_privacyValueAllowBots();
            case TLGen_PrivacyRule_privacyValueAllowChatParticipants.constructor:
                return new TLGen_PrivacyRule_privacyValueAllowChatParticipants();
            case TLGen_PrivacyRule_privacyValueAllowCloseFriends.constructor:
                return new TLGen_PrivacyRule_privacyValueAllowCloseFriends();
            case TLGen_PrivacyRule_privacyValueAllowContacts.constructor:
                return new TLGen_PrivacyRule_privacyValueAllowContacts();
            case TLGen_PrivacyRule_privacyValueAllowPremium.constructor:
                return new TLGen_PrivacyRule_privacyValueAllowPremium();
            case TLGen_PrivacyRule_privacyValueAllowUsers.constructor:
                return new TLGen_PrivacyRule_privacyValueAllowUsers();
            case TLGen_PrivacyRule_privacyValueDisallowAll.constructor:
                return new TLGen_PrivacyRule_privacyValueDisallowAll();
            case TLGen_PrivacyRule_privacyValueDisallowBots.constructor:
                return new TLGen_PrivacyRule_privacyValueDisallowBots();
            case TLGen_PrivacyRule_privacyValueDisallowChatParticipants.constructor:
                return new TLGen_PrivacyRule_privacyValueDisallowChatParticipants();
            case TLGen_PrivacyRule_privacyValueDisallowContacts.constructor:
                return new TLGen_PrivacyRule_privacyValueDisallowContacts();
            case TLGen_PrivacyRule_privacyValueDisallowUsers.constructor:
                return new TLGen_PrivacyRule_privacyValueDisallowUsers();
        }
        return null;
    }
}
