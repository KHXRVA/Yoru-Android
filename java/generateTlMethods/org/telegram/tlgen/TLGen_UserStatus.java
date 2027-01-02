// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public abstract class TLGen_UserStatus extends TLObject {
    public int expires;
    public boolean by_me;

    public static TLGen_UserStatus TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("UserStatus", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_UserStatus fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_UserStatus_userStatusEmpty.constructor:
                return new TLGen_UserStatus_userStatusEmpty();
            case TLRPC.TL_userStatusHidden.constructor:
                return new TLRPC.TL_userStatusHidden();
            case TLGen_UserStatus_userStatusLastMonth.constructor:
                return new TLGen_UserStatus_userStatusLastMonth();
            case TLGen_UserStatus_userStatusLastMonth_layer171.constructor:
                return new TLGen_UserStatus_userStatusLastMonth_layer171();
            case TLGen_UserStatus_userStatusLastWeek.constructor:
                return new TLGen_UserStatus_userStatusLastWeek();
            case TLGen_UserStatus_userStatusLastWeek_layer171.constructor:
                return new TLGen_UserStatus_userStatusLastWeek_layer171();
            case TLGen_UserStatus_userStatusOffline.constructor:
                return new TLGen_UserStatus_userStatusOffline();
            case TLGen_UserStatus_userStatusOnline.constructor:
                return new TLGen_UserStatus_userStatusOnline();
            case TLGen_UserStatus_userStatusRecently.constructor:
                return new TLGen_UserStatus_userStatusRecently();
            case TLGen_UserStatus_userStatusRecently_layer171.constructor:
                return new TLGen_UserStatus_userStatusRecently_layer171();
        }
        return null;
    }
}
