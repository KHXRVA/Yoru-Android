// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public abstract class TLGen_TodoCompletion extends TLObject {
    public int id;
    public TLGen_Peer completed_by;
    public int date;

    public static TLGen_TodoCompletion TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("TodoCompletion", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_TodoCompletion fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_TodoCompletion_todoCompletion.constructor:
                return new TLGen_TodoCompletion_todoCompletion();
            case TLRPC.TL_todoCompletion_layer216.constructor:
                return new TLRPC.TL_todoCompletion_layer216();
        }
        return null;
    }
}
