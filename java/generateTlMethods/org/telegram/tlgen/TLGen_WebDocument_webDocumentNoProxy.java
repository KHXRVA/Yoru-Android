// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public final class TLGen_WebDocument_webDocumentNoProxy extends TLGen_WebDocument {
    public static final int constructor = 0xf9c8bcc6;

    @Override
    public String getName() {
        return "webDocumentNoProxy";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        url = stream.readString(exception);
        size = stream.readInt32(exception);
        mime_type = stream.readString(exception);
        attributes = Vector.deserialize(stream, TLRPC.DocumentAttribute::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(url);
        stream.writeInt32(size);
        stream.writeString(mime_type);
        Vector.serialize(stream, attributes);
    }
}
