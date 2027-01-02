// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_help_AppUpdate extends TLObject {
    public static TLGen_help_AppUpdate TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("help.AppUpdate", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_help_AppUpdate fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_help_AppUpdate_appUpdate.constructor:
                return new TLGen_help_AppUpdate_appUpdate();
            case TLGen_help_AppUpdate_noAppUpdate.constructor:
                return new TLGen_help_AppUpdate_noAppUpdate();
        }
        return null;
    }
}
