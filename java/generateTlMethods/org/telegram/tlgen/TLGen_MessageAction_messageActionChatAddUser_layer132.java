// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.VectorLegacy;

final class TLGen_MessageAction_messageActionChatAddUser_layer132 extends TLGen_MessageAction_messageActionChatAddUser {
    public static final int constructor = 0x488a7337;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        users = VectorLegacy.deserialize_IntAsLong(stream, exception);
    }
}
