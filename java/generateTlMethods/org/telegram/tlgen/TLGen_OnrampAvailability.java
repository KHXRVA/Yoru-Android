// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_OnrampAvailability extends TLObject {
    public static final int constructor = 0xf9c84973;

    private int flags;
    public boolean allowed;
    public boolean buy_allowed;
    public String country_code;
    public String state;
    public ArrayList<TLGen_OnrampMethodAvailability> methods = new ArrayList<>();

    public static TLGen_OnrampAvailability TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_OnrampAvailability result = TLGen_OnrampAvailability.constructor != constructor ? null : new TLGen_OnrampAvailability();
        return TLdeserialize("onrampAvailability", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "onrampAvailability";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        allowed = hasFlag(flags, FLAG_0);
        buy_allowed = hasFlag(flags, FLAG_1);
        country_code = stream.readString(exception);
        if (hasFlag(flags, FLAG_2)) {
            state = stream.readString(exception);
        }
        methods = Vector.deserialize(stream, TLGen_OnrampMethodAvailability::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, allowed);
        flags = setFlag(flags, FLAG_1, buy_allowed);
        flags = setFlag(flags, FLAG_2, state != null);
        stream.writeInt32(flags);
        stream.writeString(country_code);
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(state);
        }
        Vector.serialize(stream, methods);
    }
}
