// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLParseException;

public enum TLGen_InputPrivacyKey implements TLEnum {
    inputPrivacyKeyAbout(0x3823cc40),
    inputPrivacyKeyAddedByPhone(0xd1219bdd),
    inputPrivacyKeyBirthday(0xd65a11cc),
    inputPrivacyKeyChatInvite(0xbdfb0426),
    inputPrivacyKeyForwards(0xa4dd4c08),
    inputPrivacyKeyNoPaidMessages(0xbdc597b4),
    inputPrivacyKeyPhoneCall(0xfabadc5f),
    inputPrivacyKeyPhoneNumber(0x352dafa),
    inputPrivacyKeyPhoneP2P(0xdb9e70d2),
    inputPrivacyKeyProfilePhoto(0x5719bacc),
    inputPrivacyKeySavedMusic(0x4dbe9226),
    inputPrivacyKeyStarGiftsAutoSave(0xe1732341),
    inputPrivacyKeyStatusTimestamp(0x4f96cb18),
    inputPrivacyKeyVoiceMessages(0xaee69d68);

    private final int constructor;

    TLGen_InputPrivacyKey(int constructor) {
        this.constructor = constructor;
    }

    public static TLGen_InputPrivacyKey TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_InputPrivacyKey result = fromConstructor(constructor);
        if (result == null) {
            TLParseException.doThrowOrLog(stream, "InputPrivacyKey", constructor, exception);
        }
        return result;
    }

    private static TLGen_InputPrivacyKey fromConstructor(int constructor) {
        switch (constructor) {
            case 0x3823cc40:
                return inputPrivacyKeyAbout;
            case 0xd1219bdd:
                return inputPrivacyKeyAddedByPhone;
            case 0xd65a11cc:
                return inputPrivacyKeyBirthday;
            case 0xbdfb0426:
                return inputPrivacyKeyChatInvite;
            case 0xa4dd4c08:
                return inputPrivacyKeyForwards;
            case 0xbdc597b4:
                return inputPrivacyKeyNoPaidMessages;
            case 0xfabadc5f:
                return inputPrivacyKeyPhoneCall;
            case 0x352dafa:
                return inputPrivacyKeyPhoneNumber;
            case 0xdb9e70d2:
                return inputPrivacyKeyPhoneP2P;
            case 0x5719bacc:
                return inputPrivacyKeyProfilePhoto;
            case 0x4dbe9226:
                return inputPrivacyKeySavedMusic;
            case 0xe1732341:
                return inputPrivacyKeyStarGiftsAutoSave;
            case 0x4f96cb18:
                return inputPrivacyKeyStatusTimestamp;
            case 0xaee69d68:
                return inputPrivacyKeyVoiceMessages;
        }
        return null;
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
