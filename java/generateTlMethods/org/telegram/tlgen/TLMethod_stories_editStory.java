// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_stories_editStory extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x2c63a72b;

    public int flags;
    public TLGen_InputPeer peer;
    public int id;
    public TLRPC.InputMedia media;
    public ArrayList<TLGen_MediaArea> media_areas = new ArrayList<>();
    public String caption;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public ArrayList<TLGen_InputPrivacyRule> privacy_rules = new ArrayList<>();
    public TLGen_InputDocument music;

    @Override
    public String getName() {
        return "stories.editStory";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, media != null);
        flags = setFlag(flags, FLAG_4, music != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(id);
        if (hasFlag(flags, FLAG_0)) {
            media.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_3)) {
            Vector.serialize(stream, media_areas);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(caption);
            Vector.serialize(stream, entities);
        }
        if (hasFlag(flags, FLAG_2)) {
            Vector.serialize(stream, privacy_rules);
        }
        if (hasFlag(flags, FLAG_4)) {
            music.serializeToStream(stream);
        }
    }
}
