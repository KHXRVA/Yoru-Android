// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_getQuickReplyMessages extends TLMethod<TLGen_messages_Messages> {
    public static final int constructor = 0x94a495c3;

    public int flags;
    public int shortcut_id;
    public ArrayList<Integer> id = new ArrayList<>();
    public long hash;

    @Override
    public String getName() {
        return "messages.getQuickReplyMessages";
    }

    @Override
    public TLGen_messages_Messages deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_Messages.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt32(shortcut_id);
        if (hasFlag(flags, FLAG_0)) {
            Vector.serializeInt(stream, id);
        }
        stream.writeInt64(hash);
    }
}
