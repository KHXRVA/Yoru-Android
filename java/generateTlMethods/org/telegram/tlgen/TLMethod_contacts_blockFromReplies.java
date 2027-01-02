// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_contacts_blockFromReplies extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x29a8962c;

    private int flags;
    public boolean delete_message;
    public boolean delete_history;
    public boolean report_spam;
    public int msg_id;

    @Override
    public String getName() {
        return "contacts.blockFromReplies";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, delete_message);
        flags = setFlag(flags, FLAG_1, delete_history);
        flags = setFlag(flags, FLAG_2, report_spam);
        stream.writeInt32(flags);
        stream.writeInt32(msg_id);
    }
}
