// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_BusinessAwayMessage extends TLObject {
    public static final int constructor = 0xef156a5c;

    private int flags;
    public boolean offline_only;
    public int shortcut_id;
    public TLGen_BusinessAwayMessageSchedule schedule;
    public TLGen_BusinessRecipients recipients;

    public static TLGen_BusinessAwayMessage TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_BusinessAwayMessage result = TLGen_BusinessAwayMessage.constructor != constructor ? null : new TLGen_BusinessAwayMessage();
        return TLdeserialize("businessAwayMessage", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "businessAwayMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        offline_only = hasFlag(flags, FLAG_0);
        shortcut_id = stream.readInt32(exception);
        schedule = TLGen_BusinessAwayMessageSchedule.TLdeserialize(stream, stream.readInt32(exception), exception);
        recipients = TLGen_BusinessRecipients.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, offline_only);
        stream.writeInt32(flags);
        stream.writeInt32(shortcut_id);
        schedule.serializeToStream(stream);
        recipients.serializeToStream(stream);
    }
}
