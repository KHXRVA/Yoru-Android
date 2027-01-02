// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_MessageAction_messageActionGramTransfer_layer233 extends TLGen_MessageAction_messageActionGramTransfer {
    public static final int constructor = 0x9329ea33;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~FLAG_2;
        comment_encrypted = hasFlag(flags, FLAG_1);
        amount = stream.readInt64(exception);
        peer_address = stream.readString(exception);
        transaction_id = stream.readString(exception);
        if (hasFlag(flags, FLAG_0)) {
            comment = stream.readString(exception);
        }
    }
}
