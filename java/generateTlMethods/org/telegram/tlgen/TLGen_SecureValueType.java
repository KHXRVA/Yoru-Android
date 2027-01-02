// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLParseException;

public enum TLGen_SecureValueType implements TLEnum {
    secureValueTypeAddress(0xcbe31e26),
    secureValueTypeBankStatement(0x89137c0d),
    secureValueTypeDriverLicense(0x6e425c4),
    secureValueTypeEmail(0x8e3ca7ee),
    secureValueTypeIdentityCard(0xa0d0744b),
    secureValueTypeInternalPassport(0x99a48f23),
    secureValueTypePassport(0x3dac6a00),
    secureValueTypePassportRegistration(0x99e3806a),
    secureValueTypePersonalDetails(0x9d2a81e3),
    secureValueTypePhone(0xb320aadb),
    secureValueTypeRentalAgreement(0x8b883488),
    secureValueTypeTemporaryRegistration(0xea02ec33),
    secureValueTypeUtilityBill(0xfc36954e);

    private final int constructor;

    TLGen_SecureValueType(int constructor) {
        this.constructor = constructor;
    }

    public static TLGen_SecureValueType TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_SecureValueType result = fromConstructor(constructor);
        if (result == null) {
            TLParseException.doThrowOrLog(stream, "SecureValueType", constructor, exception);
        }
        return result;
    }

    private static TLGen_SecureValueType fromConstructor(int constructor) {
        switch (constructor) {
            case 0xcbe31e26:
                return secureValueTypeAddress;
            case 0x89137c0d:
                return secureValueTypeBankStatement;
            case 0x6e425c4:
                return secureValueTypeDriverLicense;
            case 0x8e3ca7ee:
                return secureValueTypeEmail;
            case 0xa0d0744b:
                return secureValueTypeIdentityCard;
            case 0x99a48f23:
                return secureValueTypeInternalPassport;
            case 0x3dac6a00:
                return secureValueTypePassport;
            case 0x99e3806a:
                return secureValueTypePassportRegistration;
            case 0x9d2a81e3:
                return secureValueTypePersonalDetails;
            case 0xb320aadb:
                return secureValueTypePhone;
            case 0x8b883488:
                return secureValueTypeRentalAgreement;
            case 0xea02ec33:
                return secureValueTypeTemporaryRegistration;
            case 0xfc36954e:
                return secureValueTypeUtilityBill;
        }
        return null;
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
