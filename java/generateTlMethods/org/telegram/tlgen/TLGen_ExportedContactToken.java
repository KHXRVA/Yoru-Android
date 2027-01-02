// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_ExportedContactToken extends TLObject {
    public static final int constructor = 0x41bf109b;

    public String url;
    public int expires;

    public static TLGen_ExportedContactToken TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_ExportedContactToken result = TLGen_ExportedContactToken.constructor != constructor ? null : new TLGen_ExportedContactToken();
        return TLdeserialize("exportedContactToken", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "exportedContactToken";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        url = stream.readString(exception);
        expires = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(url);
        stream.writeInt32(expires);
    }
}
