// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public abstract class TLGen_MessageReactor extends TLObject {
    public int flags;
    public boolean top;
    public boolean my;
    public boolean anonymous;
    public TLGen_Peer peer_id;
    public int count;

    public static TLGen_MessageReactor TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("MessageReactor", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_MessageReactor fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_MessageReactor_messageReactor.constructor:
                return new TLGen_MessageReactor_messageReactor();
            case TLRPC.TL_messageReactor_old.constructor:
                return new TLRPC.TL_messageReactor_old();
        }
        return null;
    }
}
