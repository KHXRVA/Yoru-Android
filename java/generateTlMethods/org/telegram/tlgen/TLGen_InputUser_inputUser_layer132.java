// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_InputUser_inputUser_layer132 extends TLGen_InputUser_inputUser {
    public static final int constructor = 0xd8292816;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        user_id = stream.readInt32(exception);
        access_hash = stream.readInt64(exception);
    }
}
