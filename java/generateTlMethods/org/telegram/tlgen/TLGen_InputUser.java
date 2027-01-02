// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputUser extends TLObject {
    public long user_id;
    public long access_hash;

    public static TLGen_InputUser TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputUser", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputUser fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputUser_inputUser.constructor:
                return new TLGen_InputUser_inputUser();
            case TLGen_InputUser_inputUser_layer132.constructor:
                return new TLGen_InputUser_inputUser_layer132();
            case TLGen_InputUser_inputUserEmpty.constructor:
                return new TLGen_InputUser_inputUserEmpty();
            case TLGen_InputUser_inputUserFromMessage.constructor:
                return new TLGen_InputUser_inputUserFromMessage();
            case TLGen_InputUser_inputUserFromMessage_layer132.constructor:
                return new TLGen_InputUser_inputUserFromMessage_layer132();
            case TLGen_InputUser_inputUserSelf.constructor:
                return new TLGen_InputUser_inputUserSelf();
        }
        return null;
    }
}
