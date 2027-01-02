// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_User_userEmpty_layer132 extends TLGen_User_userEmpty {
    public static final int constructor = 0x200250ba;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt32(exception);
    }
}
