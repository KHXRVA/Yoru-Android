// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_ExportedMessageLink extends TLObject {
    public static final int constructor = 0x5dab1af4;

    public String link;
    public String html;

    public static TLGen_ExportedMessageLink TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_ExportedMessageLink result = TLGen_ExportedMessageLink.constructor != constructor ? null : new TLGen_ExportedMessageLink();
        return TLdeserialize("exportedMessageLink", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "exportedMessageLink";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        link = stream.readString(exception);
        html = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(link);
        stream.writeString(html);
    }
}
