// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionSuggestBirthday extends TLGen_MessageAction {
    public static final int constructor = 0x2c8f2a25;

    public TLGen_Birthday birthday;

    @Override
    public String getName() {
        return "messageActionSuggestBirthday";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        birthday = TLGen_Birthday.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        birthday.serializeToStream(stream);
    }
}
