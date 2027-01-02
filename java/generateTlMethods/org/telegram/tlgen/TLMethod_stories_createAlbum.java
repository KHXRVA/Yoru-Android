// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_stories_createAlbum extends TLMethod<TLGen_StoryAlbum> {
    public static final int constructor = 0xa36396e5;

    public TLGen_InputPeer peer;
    public String title;
    public ArrayList<Integer> stories = new ArrayList<>();

    @Override
    public String getName() {
        return "stories.createAlbum";
    }

    @Override
    public TLGen_StoryAlbum deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_StoryAlbum.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeString(title);
        Vector.serializeInt(stream, stories);
    }
}
