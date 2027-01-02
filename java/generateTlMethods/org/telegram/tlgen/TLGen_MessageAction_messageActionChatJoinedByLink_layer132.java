// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_MessageAction_messageActionChatJoinedByLink_layer132 extends TLGen_MessageAction_messageActionChatJoinedByLink {
    public static final int constructor = 0xf89cf5e8;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        inviter_id = stream.readInt32(exception);
    }
}
