// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.VectorLegacy;

final class TLGen_MessageAction_messageActionChatCreate_layer132 extends TLGen_MessageAction_messageActionChatCreate {
    public static final int constructor = 0xa6638b9a;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        title = stream.readString(exception);
        users = VectorLegacy.deserialize_IntAsLong(stream, exception);
    }
}
