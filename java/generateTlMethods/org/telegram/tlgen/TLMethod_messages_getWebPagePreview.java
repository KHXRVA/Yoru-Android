// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_getWebPagePreview extends TLMethod<TLGen_messages_WebPagePreview> {
    public static final int constructor = 0x570d6f6f;

    private int flags;
    public String message;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.getWebPagePreview";
    }

    @Override
    public TLGen_messages_WebPagePreview deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_WebPagePreview.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeString(message);
        if (hasFlag(flags, FLAG_3)) {
            Vector.serialize(stream, entities);
        }
    }
}
