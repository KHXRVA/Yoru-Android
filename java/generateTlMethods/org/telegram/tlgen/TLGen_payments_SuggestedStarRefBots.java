// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_payments_SuggestedStarRefBots extends TLObject {
    public static final int constructor = 0xb4d5d859;

    private int flags;
    public int count;
    public ArrayList<TLGen_StarRefProgram> suggested_bots = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();
    public String next_offset;

    public static TLGen_payments_SuggestedStarRefBots TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_payments_SuggestedStarRefBots result = TLGen_payments_SuggestedStarRefBots.constructor != constructor ? null : new TLGen_payments_SuggestedStarRefBots();
        return TLdeserialize("payments.suggestedStarRefBots", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "payments.suggestedStarRefBots";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        count = stream.readInt32(exception);
        suggested_bots = Vector.deserialize(stream, TLGen_StarRefProgram::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_0)) {
            next_offset = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, next_offset != null);
        stream.writeInt32(flags);
        stream.writeInt32(count);
        Vector.serialize(stream, suggested_bots);
        Vector.serialize(stream, users);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(next_offset);
        }
    }
}
