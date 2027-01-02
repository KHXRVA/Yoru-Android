// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_MessageAction_messageActionGiveawayResults_layer186 extends TLGen_MessageAction_messageActionGiveawayResults {
    public static final int constructor = 0x2a9fadc5;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        winners_count = stream.readInt32(exception);
        unclaimed_count = stream.readInt32(exception);
    }
}
