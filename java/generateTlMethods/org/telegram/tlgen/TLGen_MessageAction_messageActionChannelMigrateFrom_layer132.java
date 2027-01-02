// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_MessageAction_messageActionChannelMigrateFrom_layer132 extends TLGen_MessageAction_messageActionChannelMigrateFrom {
    public static final int constructor = 0xb055eaee;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        title = stream.readString(exception);
        chat_id = stream.readInt32(exception);
    }
}
