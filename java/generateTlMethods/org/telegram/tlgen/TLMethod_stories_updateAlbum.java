// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_stories_updateAlbum extends TLMethod<TLGen_StoryAlbum> {
    public static final int constructor = 0x5e5259b6;

    private int flags;
    public TLGen_InputPeer peer;
    public int album_id;
    public String title;
    public ArrayList<Integer> delete_stories;
    public ArrayList<Integer> add_stories;
    public ArrayList<Integer> order;

    @Override
    public String getName() {
        return "stories.updateAlbum";
    }

    @Override
    public TLGen_StoryAlbum deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_StoryAlbum.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, title != null);
        flags = setFlag(flags, FLAG_1, delete_stories != null);
        flags = setFlag(flags, FLAG_2, add_stories != null);
        flags = setFlag(flags, FLAG_3, order != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(album_id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(title);
        }
        if (hasFlag(flags, FLAG_1)) {
            Vector.serializeInt(stream, delete_stories);
        }
        if (hasFlag(flags, FLAG_2)) {
            Vector.serializeInt(stream, add_stories);
        }
        if (hasFlag(flags, FLAG_3)) {
            Vector.serializeInt(stream, order);
        }
    }
}
