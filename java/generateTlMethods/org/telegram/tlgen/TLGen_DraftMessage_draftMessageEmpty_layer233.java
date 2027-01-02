// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_DraftMessage_draftMessageEmpty_layer233 extends TLGen_DraftMessage_draftMessageEmpty {
    public static final int constructor = 0x1b0c841a;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~FLAG_1;
        if (hasFlag(flags, FLAG_0)) {
            date = stream.readInt32(exception);
        }
    }
}
