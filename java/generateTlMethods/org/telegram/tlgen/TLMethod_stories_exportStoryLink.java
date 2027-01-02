// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_stories_exportStoryLink extends TLMethod<TLGen_ExportedStoryLink> {
    public static final int constructor = 0x7b8def20;

    public TLGen_InputPeer peer;
    public int id;

    @Override
    public String getName() {
        return "stories.exportStoryLink";
    }

    @Override
    public TLGen_ExportedStoryLink deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_ExportedStoryLink.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(id);
    }
}
