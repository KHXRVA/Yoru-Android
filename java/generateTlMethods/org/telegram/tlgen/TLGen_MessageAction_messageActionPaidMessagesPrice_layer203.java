// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_MessageAction_messageActionPaidMessagesPrice_layer203 extends TLGen_MessageAction_messageActionPaidMessagesPrice {
    public static final int constructor = 0xbcd71419;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        stars = stream.readInt64(exception);
    }
}
