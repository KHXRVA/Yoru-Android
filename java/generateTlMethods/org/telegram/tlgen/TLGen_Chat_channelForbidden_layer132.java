// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_Chat_channelForbidden_layer132 extends TLGen_Chat_channelForbidden {
    public static final int constructor = 0x289da732;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~FLAG_10;
        broadcast = hasFlag(flags, FLAG_5);
        megagroup = hasFlag(flags, FLAG_8);
        id = stream.readInt32(exception);
        access_hash = stream.readInt64(exception);
        title = stream.readString(exception);
        if (hasFlag(flags, FLAG_16)) {
            until_date = stream.readInt32(exception);
        }
    }
}
