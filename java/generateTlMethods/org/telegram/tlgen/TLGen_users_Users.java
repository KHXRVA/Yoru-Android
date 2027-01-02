// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

import java.util.ArrayList;

public abstract class TLGen_users_Users extends TLObject {
    public int count;
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_users_Users TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("users.Users", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_users_Users fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_users_Users_users.constructor:
                return new TLGen_users_Users_users();
            case TLGen_users_Users_usersSlice.constructor:
                return new TLGen_users_Users_usersSlice();
        }
        return null;
    }
}
