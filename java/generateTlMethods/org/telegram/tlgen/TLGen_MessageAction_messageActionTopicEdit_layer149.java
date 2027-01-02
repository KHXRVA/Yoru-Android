// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_MessageAction_messageActionTopicEdit_layer149 extends TLGen_MessageAction_messageActionTopicEdit {
    public static final int constructor = 0xb18a431c;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~FLAG_3;
        if (hasFlag(flags, FLAG_0)) {
            title = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            icon_emoji_id = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            closed = stream.readBool(exception);
        }
    }
}
