// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_MessageFwdHeader_messageFwdHeader_layer169 extends TLGen_MessageFwdHeader_messageFwdHeader {
    public static final int constructor = 0x5f777dce;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~(FLAG_8 | FLAG_9 | FLAG_10 | FLAG_11);
        imported = hasFlag(flags, FLAG_7);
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
        if (hasFlag(flags, FLAG_6)) {
            psa_type = stream.readString(exception);
        }
    }
}
