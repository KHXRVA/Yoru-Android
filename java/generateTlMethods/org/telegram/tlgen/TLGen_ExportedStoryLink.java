// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_ExportedStoryLink extends TLObject {
    public static final int constructor = 0x3fc9053b;

    public String link;

    public static TLGen_ExportedStoryLink TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_ExportedStoryLink result = TLGen_ExportedStoryLink.constructor != constructor ? null : new TLGen_ExportedStoryLink();
        return TLdeserialize("exportedStoryLink", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "exportedStoryLink";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        link = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(link);
    }
}
