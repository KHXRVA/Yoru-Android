// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_SendMessageAction_sendMessageTextDraftAction extends TLGen_SendMessageAction {
    public static final int constructor = 0x3630b85a;

    private int flags;
    public boolean can_stop;
    public boolean keep_on_stop;
    public long random_id;
    public TLRPC.TL_textWithEntities text;

    @Override
    public String getName() {
        return "sendMessageTextDraftAction";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        can_stop = hasFlag(flags, FLAG_0);
        keep_on_stop = hasFlag(flags, FLAG_1);
        random_id = stream.readInt64(exception);
        text = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, can_stop);
        flags = setFlag(flags, FLAG_1, keep_on_stop);
        stream.writeInt32(flags);
        stream.writeInt64(random_id);
        text.serializeToStream(stream);
    }
}
