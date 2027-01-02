// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_stories_startLive extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xd069ccde;

    private int flags;
    public boolean pinned;
    public boolean noforwards;
    public boolean rtmp_stream;
    public TLGen_InputPeer peer;
    public String caption;
    public ArrayList<TLRPC.MessageEntity> entities;
    public ArrayList<TLGen_InputPrivacyRule> privacy_rules = new ArrayList<>();
    public long random_id;
    public Boolean messages_enabled;
    public Long send_paid_messages_stars;

    @Override
    public String getName() {
        return "stories.startLive";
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
        flags = setFlag(flags, FLAG_5, rtmp_stream);
        flags = setFlag(flags, FLAG_0, caption != null);
        flags = setFlag(flags, FLAG_1, entities != null);
        flags = setFlag(flags, FLAG_6, messages_enabled != null);
        flags = setFlag(flags, FLAG_7, send_paid_messages_stars != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(caption);
        }
        if (hasFlag(flags, FLAG_1)) {
            Vector.serialize(stream, entities);
        }
        Vector.serialize(stream, privacy_rules);
        stream.writeInt64(random_id);
        if (hasFlag(flags, FLAG_6)) {
            stream.writeBool(messages_enabled);
        }
        if (hasFlag(flags, FLAG_7)) {
            stream.writeInt64(send_paid_messages_stars);
        }
    }
}
