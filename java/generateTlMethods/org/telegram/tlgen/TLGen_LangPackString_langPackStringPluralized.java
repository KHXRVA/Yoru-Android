// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_LangPackString_langPackStringPluralized extends TLGen_LangPackString {
    public static final int constructor = 0x6c47ac9f;

    private int flags;

    @Override
    public String getName() {
        return "langPackStringPluralized";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        key = stream.readString(exception);
        if (hasFlag(flags, FLAG_0)) {
            zero_value = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            one_value = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            two_value = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            few_value = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            many_value = stream.readString(exception);
        }
        other_value = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeString(key);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(zero_value);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(one_value);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(two_value);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(few_value);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeString(many_value);
        }
        stream.writeString(other_value);
    }
}
