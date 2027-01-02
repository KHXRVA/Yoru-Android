// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_getCustomEmojiDocuments extends TLMethod<Vector<TLRPC.Document>> {
    public static final int constructor = 0xd9ab0f54;

    public ArrayList<Long> document_id = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.getCustomEmojiDocuments";
    }

    @Override
    public Vector<TLRPC.Document> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLRPC.Document::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serializeLong(stream, document_id);
    }
}
