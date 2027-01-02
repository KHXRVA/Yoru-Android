// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_ConnectedBotStarRef extends TLObject {
    public static final int constructor = 0x19a13f71;

    private int flags;
    public boolean revoked;
    public String url;
    public int date;
    public long bot_id;
    public int commission_permille;
    public int duration_months;
    public long participants;
    public long revenue;

    public static TLGen_ConnectedBotStarRef TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_ConnectedBotStarRef result = TLGen_ConnectedBotStarRef.constructor != constructor ? null : new TLGen_ConnectedBotStarRef();
        return TLdeserialize("connectedBotStarRef", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "connectedBotStarRef";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        revoked = hasFlag(flags, FLAG_1);
        url = stream.readString(exception);
        date = stream.readInt32(exception);
        bot_id = stream.readInt64(exception);
        commission_permille = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            duration_months = stream.readInt32(exception);
        }
        participants = stream.readInt64(exception);
        revenue = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, revoked);
        stream.writeInt32(flags);
        stream.writeString(url);
        stream.writeInt32(date);
        stream.writeInt64(bot_id);
        stream.writeInt32(commission_permille);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(duration_months);
        }
        stream.writeInt64(participants);
        stream.writeInt64(revenue);
    }
}
