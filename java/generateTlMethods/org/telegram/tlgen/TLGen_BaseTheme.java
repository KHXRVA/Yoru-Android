// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLParseException;

public enum TLGen_BaseTheme implements TLEnum {
    baseThemeArctic(0x5b11125a),
    baseThemeClassic(0xc3a12462),
    baseThemeDay(0xfbd81688),
    baseThemeNight(0xb7b31ea8),
    baseThemeTinted(0x6d5f77ee);

    private final int constructor;

    TLGen_BaseTheme(int constructor) {
        this.constructor = constructor;
    }

    public static TLGen_BaseTheme TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_BaseTheme result = fromConstructor(constructor);
        if (result == null) {
            TLParseException.doThrowOrLog(stream, "BaseTheme", constructor, exception);
        }
        return result;
    }

    private static TLGen_BaseTheme fromConstructor(int constructor) {
        switch (constructor) {
            case 0x5b11125a:
                return baseThemeArctic;
            case 0xc3a12462:
                return baseThemeClassic;
            case 0xfbd81688:
                return baseThemeDay;
            case 0xb7b31ea8:
                return baseThemeNight;
            case 0x6d5f77ee:
                return baseThemeTinted;
        }
        return null;
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
