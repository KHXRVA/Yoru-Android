// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_MessageAction_messageActionSetMessagesTTL_layer149 extends TLGen_MessageAction_messageActionSetMessagesTTL {
    public static final int constructor = 0xaa1afbfd;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        period = stream.readInt32(exception);
    }
}
