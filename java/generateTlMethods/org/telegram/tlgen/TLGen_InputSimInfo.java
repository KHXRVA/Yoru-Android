// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_InputSimInfo extends TLObject {
    public static final int constructor = 0xaa73cfff;

    public int flags;
    public boolean ambiguous;
    public int subscription_id;
    public String carrier;
    public String ios_token;

    public static TLGen_InputSimInfo TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_InputSimInfo result = TLGen_InputSimInfo.constructor != constructor ? null : new TLGen_InputSimInfo();
        return TLdeserialize("inputSimInfo", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "inputSimInfo";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        ambiguous = hasFlag(flags, FLAG_1);
        if (hasFlag(flags, FLAG_0)) {
            subscription_id = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            carrier = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            ios_token = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, ambiguous);
        flags = setFlag(flags, FLAG_2, carrier != null);
        flags = setFlag(flags, FLAG_3, ios_token != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(subscription_id);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(carrier);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(ios_token);
        }
    }
}
