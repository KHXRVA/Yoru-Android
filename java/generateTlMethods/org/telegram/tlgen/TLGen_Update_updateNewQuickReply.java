// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateNewQuickReply extends TLGen_Update {
    public static final int constructor = 0xf53da717;

    public TLGen_QuickReply quick_reply;

    @Override
    public String getName() {
        return "updateNewQuickReply";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        quick_reply = TLGen_QuickReply.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        quick_reply.serializeToStream(stream);
    }
}
