// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLParseException;

public enum TLGen_PrivacyKey implements TLEnum {
    privacyKeyAbout(0xa486b761),
    privacyKeyAddedByPhone(0x42ffd42b),
    privacyKeyBirthday(0x2000a518),
    privacyKeyChatInvite(0x500e6dfa),
    privacyKeyForwards(0x69ec56a3),
    privacyKeyNoPaidMessages(0x17d348d2),
    privacyKeyPhoneCall(0x3d662b7b),
    privacyKeyPhoneNumber(0xd19ae46d),
    privacyKeyPhoneP2P(0x39491cc8),
    privacyKeyProfilePhoto(0x96151fed),
    privacyKeySavedMusic(0xff7a571b),
    privacyKeyStarGiftsAutoSave(0x2ca4fdf8),
    privacyKeyStatusTimestamp(0xbc2eab30),
    privacyKeyVoiceMessages(0x697f414);

    private final int constructor;

    TLGen_PrivacyKey(int constructor) {
        this.constructor = constructor;
    }

    public static TLGen_PrivacyKey TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_PrivacyKey result = fromConstructor(constructor);
        if (result == null) {
            TLParseException.doThrowOrLog(stream, "PrivacyKey", constructor, exception);
        }
        return result;
    }

    private static TLGen_PrivacyKey fromConstructor(int constructor) {
        switch (constructor) {
            case 0xa486b761:
                return privacyKeyAbout;
            case 0x42ffd42b:
                return privacyKeyAddedByPhone;
            case 0x2000a518:
                return privacyKeyBirthday;
            case 0x500e6dfa:
                return privacyKeyChatInvite;
            case 0x69ec56a3:
                return privacyKeyForwards;
            case 0x17d348d2:
                return privacyKeyNoPaidMessages;
            case 0x3d662b7b:
                return privacyKeyPhoneCall;
            case 0xd19ae46d:
                return privacyKeyPhoneNumber;
            case 0x39491cc8:
                return privacyKeyPhoneP2P;
            case 0x96151fed:
                return privacyKeyProfilePhoto;
            case 0xff7a571b:
                return privacyKeySavedMusic;
            case 0x2ca4fdf8:
                return privacyKeyStarGiftsAutoSave;
            case 0xbc2eab30:
                return privacyKeyStatusTimestamp;
            case 0x697f414:
                return privacyKeyVoiceMessages;
        }
        return null;
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
