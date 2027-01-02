// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_MessageFwdHeader_messageFwdHeader extends TLGen_MessageFwdHeader {
    public static final int constructor = 0x4e4df4bb;

    @Override
    public String getName() {
        return "messageFwdHeader";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        imported = hasFlag(flags, FLAG_7);
        saved_out = hasFlag(flags, FLAG_11);
        if (hasFlag(flags, FLAG_0)) {
            from_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_5)) {
            from_name = stream.readString(exception);
        }
        date = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_2)) {
            channel_post = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            post_author = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            saved_from_peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
            saved_from_msg_id = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_8)) {
            saved_from_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_9)) {
            saved_from_name = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_10)) {
            saved_date = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_6)) {
            psa_type = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_7, imported);
        flags = setFlag(flags, FLAG_11, saved_out);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            from_id.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_5)) {
            stream.writeString(from_name);
        }
        stream.writeInt32(date);
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt32(channel_post);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(post_author);
        }
        if (hasFlag(flags, FLAG_4)) {
            saved_from_peer.serializeToStream(stream);
            stream.writeInt32(saved_from_msg_id);
        }
        if (hasFlag(flags, FLAG_8)) {
            saved_from_id.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_9)) {
            stream.writeString(saved_from_name);
        }
        if (hasFlag(flags, FLAG_10)) {
            stream.writeInt32(saved_date);
        }
        if (hasFlag(flags, FLAG_6)) {
            stream.writeString(psa_type);
        }
    }
}
