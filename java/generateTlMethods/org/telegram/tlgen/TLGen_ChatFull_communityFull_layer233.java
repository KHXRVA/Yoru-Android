// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

final class TLGen_ChatFull_communityFull_layer233 extends TLGen_ChatFull_communityFull {
    public static final int constructor = 0xcbb7a507;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~FLAG_3;
        id = stream.readInt64(exception);
        about = stream.readString(exception);
        chat_photo = TLRPC.Photo.TLdeserialize(stream, stream.readInt32(exception), exception);
        linked_peers = Vector.deserialize(stream, TLGen_CommunityPeer::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_1)) {
            admins_count = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            kicked_count = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_0)) {
            requests_pending = stream.readInt32(exception);
        }
    }
}
