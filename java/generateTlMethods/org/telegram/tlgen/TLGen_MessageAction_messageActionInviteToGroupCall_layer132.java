// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.VectorLegacy;

final class TLGen_MessageAction_messageActionInviteToGroupCall_layer132 extends TLGen_MessageAction_messageActionInviteToGroupCall {
    public static final int constructor = 0x76b9f11a;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        call = TLGen_InputGroupCall.TLdeserialize(stream, stream.readInt32(exception), exception);
        users = VectorLegacy.deserialize_IntAsLong(stream, exception);
    }
}
