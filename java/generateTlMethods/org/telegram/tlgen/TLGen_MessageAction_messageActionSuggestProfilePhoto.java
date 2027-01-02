// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_MessageAction_messageActionSuggestProfilePhoto extends TLGen_MessageAction {
    public static final int constructor = 0x57de635e;

    @Override
    public String getName() {
        return "messageActionSuggestProfilePhoto";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        photo = TLRPC.Photo.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        photo.serializeToStream(stream);
    }
}
