// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_chatlists;

public abstract class TLGen_chatlists_ChatlistInvite extends TLObject {
    public static TLGen_chatlists_ChatlistInvite TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("chatlists.ChatlistInvite", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_chatlists_ChatlistInvite fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_chatlists_ChatlistInvite_chatlistInvite.constructor:
                return new TLGen_chatlists_ChatlistInvite_chatlistInvite();
            case TL_chatlists.TL_chatlists_chatlistInvite_layer195.constructor:
                return new TL_chatlists.TL_chatlists_chatlistInvite_layer195();
            case TLGen_chatlists_ChatlistInvite_chatlistInviteAlready.constructor:
                return new TLGen_chatlists_ChatlistInvite_chatlistInviteAlready();
        }
        return null;
    }
}
