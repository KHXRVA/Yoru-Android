// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public class TLGen_ChatFull_communityFull extends TLGen_ChatFull {
    public static final int constructor = 0x706702fb;

    @Override
    public String getName() {
        return "communityFull";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        id = stream.readInt64(exception);
        about = stream.readString(exception);
        chat_photo = TLRPC.Photo.TLdeserialize(stream, stream.readInt32(exception), exception);
        linked_peers = Vector.deserialize(stream, TLGen_CommunityPeer::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_3)) {
            notify_settings = TLGen_PeerNotifySettings.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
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

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_3, notify_settings != null);
        stream.writeInt32(flags);
        stream.writeInt64(id);
        stream.writeString(about);
        chat_photo.serializeToStream(stream);
        Vector.serialize(stream, linked_peers);
        if (hasFlag(flags, FLAG_3)) {
            notify_settings.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(admins_count);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt32(kicked_count);
        }
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(requests_pending);
        }
    }
}
