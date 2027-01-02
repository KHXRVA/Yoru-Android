// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_InputWebDocument extends TLObject {
    public static final int constructor = 0x9bed434d;

    public String url;
    public int size;
    public String mime_type;
    public ArrayList<TLRPC.DocumentAttribute> attributes = new ArrayList<>();

    public static TLGen_InputWebDocument TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_InputWebDocument result = TLGen_InputWebDocument.constructor != constructor ? null : new TLGen_InputWebDocument();
        return TLdeserialize("inputWebDocument", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "inputWebDocument";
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
