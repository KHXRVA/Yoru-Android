// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public class TLGen_WebDocument_webDocument extends TLGen_WebDocument {
    public static final int constructor = 0x1c570ed1;

    @Override
    public String getName() {
        return "webDocument";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        url = stream.readString(exception);
        access_hash = stream.readInt64(exception);
        size = stream.readInt32(exception);
        mime_type = stream.readString(exception);
        attributes = Vector.deserialize(stream, TLRPC.DocumentAttribute::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(url);
        stream.writeInt64(access_hash);
        stream.writeInt32(size);
        stream.writeString(mime_type);
        Vector.serialize(stream, attributes);
    }
}
