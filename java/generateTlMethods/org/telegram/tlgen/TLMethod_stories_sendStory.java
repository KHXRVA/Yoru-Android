// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_stories_sendStory extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x8f9e6898;

    public int flags;
    public boolean pinned;
    public boolean noforwards;
    public boolean fwd_modified;
    public TLGen_InputPeer peer;
    public TLRPC.InputMedia media;
    public ArrayList<TLGen_MediaArea> media_areas = new ArrayList<>();
    public String caption;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public ArrayList<TLGen_InputPrivacyRule> privacy_rules = new ArrayList<>();
    public long random_id;
    public int period;
    public TLGen_InputPeer fwd_from_id;
    public int fwd_from_story;
    public ArrayList<Integer> albums;
    public TLGen_InputDocument music;

    @Override
    public String getName() {
        return "stories.sendStory";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, pinned);
        flags = setFlag(flags, FLAG_4, noforwards);
        flags = setFlag(flags, FLAG_7, fwd_modified);
        flags = setFlag(flags, FLAG_0, caption != null);
        flags = setFlag(flags, FLAG_8, albums != null);
        flags = setFlag(flags, FLAG_9, music != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        media.serializeToStream(stream);
        if (hasFlag(flags, FLAG_5)) {
            Vector.serialize(stream, media_areas);
        }
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(caption);
        }
        if (hasFlag(flags, FLAG_1)) {
            Vector.serialize(stream, entities);
        }
        Vector.serialize(stream, privacy_rules);
        stream.writeInt64(random_id);
        if (hasFlag(flags, FLAG_3)) {
            stream.writeInt32(period);
        }
        if (hasFlag(flags, FLAG_6)) {
            fwd_from_id.serializeToStream(stream);
            stream.writeInt32(fwd_from_story);
        }
        if (hasFlag(flags, FLAG_8)) {
            Vector.serializeInt(stream, albums);
        }
        if (hasFlag(flags, FLAG_9)) {
            music.serializeToStream(stream);
        }
    }
}
