// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_Chat_channelForbidden_layer52 extends TLGen_Chat_channelForbidden {
    public static final int constructor = 0x2d85832c;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt32(exception);
        access_hash = stream.readInt64(exception);
        title = stream.readString(exception);
    }
}
