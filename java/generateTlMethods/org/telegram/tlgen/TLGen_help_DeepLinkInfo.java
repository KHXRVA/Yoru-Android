// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_help_DeepLinkInfo extends TLObject {
    public static TLGen_help_DeepLinkInfo TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("help.DeepLinkInfo", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_help_DeepLinkInfo fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_help_DeepLinkInfo_deepLinkInfo.constructor:
                return new TLGen_help_DeepLinkInfo_deepLinkInfo();
            case TLGen_help_DeepLinkInfo_deepLinkInfoEmpty.constructor:
                return new TLGen_help_DeepLinkInfo_deepLinkInfoEmpty();
        }
        return null;
    }
}
