// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_Chat_community extends TLGen_Chat {
    public static final int constructor = 0x65efe954;

    @Override
    public String getName() {
        return "community";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        creator = hasFlag(flags, FLAG_0);
        left = hasFlag(flags, FLAG_2);
        min = hasFlag(flags, FLAG_12);
        flags2 = stream.readInt32(exception);
        collapsed_in_dialogs = hasFlag(flags2, FLAG_20);
        id = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_13)) {
            access_hash = stream.readInt64(exception);
        }
        title = stream.readString(exception);
        photo = TLRPC.ChatPhoto.TLdeserialize(stream, stream.readInt32(exception), exception);
        date = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_14)) {
            admin_rights = TLRPC.TL_chatAdminRights.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_18)) {
            default_banned_rights = TLRPC.TL_chatBannedRights.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, creator);
        flags = setFlag(flags, FLAG_2, left);
        flags = setFlag(flags, FLAG_12, min);
        flags = setFlag(flags, FLAG_14, admin_rights != null);
        flags = setFlag(flags, FLAG_18, default_banned_rights != null);
        stream.writeInt32(flags);
        flags2 = setFlag(flags2, FLAG_20, collapsed_in_dialogs);
        stream.writeInt32(flags2);
        stream.writeInt64(id);
        if (hasFlag(flags, FLAG_13)) {
            stream.writeInt64(access_hash);
        }
        stream.writeString(title);
        photo.serializeToStream(stream);
        stream.writeInt32(date);
        if (hasFlag(flags, FLAG_14)) {
            admin_rights.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_18)) {
            default_banned_rights.serializeToStream(stream);
        }
    }
}
