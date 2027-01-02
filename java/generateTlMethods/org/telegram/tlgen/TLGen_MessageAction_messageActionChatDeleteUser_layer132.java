// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_MessageAction_messageActionChatDeleteUser_layer132 extends TLGen_MessageAction_messageActionChatDeleteUser {
    public static final int constructor = 0xb2ae9b0c;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        user_id = stream.readInt32(exception);
    }
}
