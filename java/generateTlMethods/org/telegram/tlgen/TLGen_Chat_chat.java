// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public class TLGen_Chat_chat extends TLGen_Chat {
    public static final int constructor = 0x41cbf256;

    @Override
    public String getName() {
        return "chat";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        creator = hasFlag(flags, FLAG_0);
        left = hasFlag(flags, FLAG_2);
        deactivated = hasFlag(flags, FLAG_5);
        call_active = hasFlag(flags, FLAG_23);
        call_not_empty = hasFlag(flags, FLAG_24);
        noforwards = hasFlag(flags, FLAG_25);
        id = stream.readInt64(exception);
        title = stream.readString(exception);
        photo = TLRPC.ChatPhoto.TLdeserialize(stream, stream.readInt32(exception), exception);
        participants_count = stream.readInt32(exception);
        date = stream.readInt32(exception);
        version = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_6)) {
            migrated_to = TLGen_InputChannel.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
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
        flags = setFlag(flags, FLAG_5, deactivated);
        flags = setFlag(flags, FLAG_23, call_active);
        flags = setFlag(flags, FLAG_24, call_not_empty);
        flags = setFlag(flags, FLAG_25, noforwards);
        stream.writeInt32(flags);
        stream.writeInt64(id);
        stream.writeString(title);
        photo.serializeToStream(stream);
        stream.writeInt32(participants_count);
        stream.writeInt32(date);
        stream.writeInt32(version);
        if (hasFlag(flags, FLAG_6)) {
            migrated_to.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_14)) {
            admin_rights.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_18)) {
            default_banned_rights.serializeToStream(stream);
        }
    }
}
