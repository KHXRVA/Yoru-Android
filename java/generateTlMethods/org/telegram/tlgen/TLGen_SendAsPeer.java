// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_SendAsPeer extends TLObject {
    public static final int constructor = 0xb81c7034;

    private int flags;
    public boolean premium_required;
    public TLGen_Peer peer;

    public static TLGen_SendAsPeer TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_SendAsPeer result = TLGen_SendAsPeer.constructor != constructor ? null : new TLGen_SendAsPeer();
        return TLdeserialize("sendAsPeer", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "sendAsPeer";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        premium_required = hasFlag(flags, FLAG_0);
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, premium_required);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
    }
}
