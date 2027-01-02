// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_Chat_chatForbidden_layer132 extends TLGen_Chat_chatForbidden {
    public static final int constructor = 0x7328bdb;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt32(exception);
        title = stream.readString(exception);
    }
}
