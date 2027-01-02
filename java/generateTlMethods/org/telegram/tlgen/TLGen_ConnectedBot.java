// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_account;

public final class TLGen_ConnectedBot extends TLObject {
    public static final int constructor = 0x33ed001;

    public int flags;
    public long bot_id;
    public TLGen_BusinessBotRecipients recipients;
    public TL_account.TL_businessBotRights rights;
    public String device;
    public int date;
    public String location;

    public static TLGen_ConnectedBot TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_ConnectedBot result = TLGen_ConnectedBot.constructor != constructor ? null : new TLGen_ConnectedBot();
        return TLdeserialize("connectedBot", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "connectedBot";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        bot_id = stream.readInt64(exception);
        recipients = TLGen_BusinessBotRecipients.TLdeserialize(stream, stream.readInt32(exception), exception);
        rights = TL_account.TL_businessBotRights.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_0)) {
            device = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            date = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            location = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt64(bot_id);
        recipients.serializeToStream(stream);
        rights.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(device);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(date);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(location);
        }
    }
}
