// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_InputBusinessGreetingMessage extends TLObject {
    public static final int constructor = 0x194cb3b;

    public int shortcut_id;
    public TLGen_InputBusinessRecipients recipients;
    public int no_activity_days;

    public static TLGen_InputBusinessGreetingMessage TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_InputBusinessGreetingMessage result = TLGen_InputBusinessGreetingMessage.constructor != constructor ? null : new TLGen_InputBusinessGreetingMessage();
        return TLdeserialize("inputBusinessGreetingMessage", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "inputBusinessGreetingMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        shortcut_id = stream.readInt32(exception);
        recipients = TLGen_InputBusinessRecipients.TLdeserialize(stream, stream.readInt32(exception), exception);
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
