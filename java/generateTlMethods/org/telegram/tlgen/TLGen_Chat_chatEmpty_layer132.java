// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_Chat_chatEmpty_layer132 extends TLGen_Chat_chatEmpty {
    public static final int constructor = 0x9ba2d800;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt32(exception);
    }
}
