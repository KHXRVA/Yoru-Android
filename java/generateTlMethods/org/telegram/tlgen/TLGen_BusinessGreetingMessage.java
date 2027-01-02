// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_BusinessGreetingMessage extends TLObject {
    public static final int constructor = 0xe519abab;

    public int shortcut_id;
    public TLGen_BusinessRecipients recipients;
    public int no_activity_days;

    public static TLGen_BusinessGreetingMessage TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_BusinessGreetingMessage result = TLGen_BusinessGreetingMessage.constructor != constructor ? null : new TLGen_BusinessGreetingMessage();
        return TLdeserialize("businessGreetingMessage", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "businessGreetingMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        shortcut_id = stream.readInt32(exception);
        recipients = TLGen_BusinessRecipients.TLdeserialize(stream, stream.readInt32(exception), exception);
        no_activity_days = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(shortcut_id);
        recipients.serializeToStream(stream);
        stream.writeInt32(no_activity_days);
    }
}
