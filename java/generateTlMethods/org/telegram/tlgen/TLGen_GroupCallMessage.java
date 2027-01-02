// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public abstract class TLGen_GroupCallMessage extends TLObject {
    public boolean from_admin;
    public int id;
    public TLGen_Peer from_id;
    public int date;
    public TLRPC.TL_textWithEntities message;
    public long paid_message_stars;

    public static TLGen_GroupCallMessage TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("GroupCallMessage", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_GroupCallMessage fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_GroupCallMessage_groupCallMessage.constructor:
                return new TLGen_GroupCallMessage_groupCallMessage();
            case TLRPC.TL_groupCallMessage_layer216.constructor:
                return new TLRPC.TL_groupCallMessage_layer216();
        }
        return null;
    }
}
