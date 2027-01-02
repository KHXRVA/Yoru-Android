// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_MessageAction_messageActionChatMigrateTo_layer132 extends TLGen_MessageAction_messageActionChatMigrateTo {
    public static final int constructor = 0x51bdb021;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        channel_id = stream.readInt32(exception);
    }
}
