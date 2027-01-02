// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputGroupCall extends TLObject {
    public long id;
    public long access_hash;
    public String slug;
    public int msg_id;

    public static TLGen_InputGroupCall TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputGroupCall", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputGroupCall fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputGroupCall_inputGroupCall.constructor:
                return new TLGen_InputGroupCall_inputGroupCall();
            case TLGen_InputGroupCall_inputGroupCallInviteMessage.constructor:
                return new TLGen_InputGroupCall_inputGroupCallInviteMessage();
            case TLGen_InputGroupCall_inputGroupCallSlug.constructor:
                return new TLGen_InputGroupCall_inputGroupCallSlug();
        }
        return null;
    }
}
