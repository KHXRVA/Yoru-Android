// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_MessageAction_messageActionTopicEdit extends TLGen_MessageAction {
    public static final int constructor = 0xc0944820;

    public long icon_emoji_id;
    public boolean closed;
    public boolean hidden;

    @Override
    public String getName() {
        return "messageActionTopicEdit";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            title = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            icon_emoji_id = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            closed = stream.readBool(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            hidden = stream.readBool(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(title);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt64(icon_emoji_id);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeBool(closed);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeBool(hidden);
        }
    }
}
