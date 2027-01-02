// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_help_UserInfo extends TLObject {
    public static TLGen_help_UserInfo TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("help.UserInfo", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_help_UserInfo fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_help_UserInfo_userInfo.constructor:
                return new TLGen_help_UserInfo_userInfo();
            case TLGen_help_UserInfo_userInfoEmpty.constructor:
                return new TLGen_help_UserInfo_userInfoEmpty();
        }
        return null;
    }
}
