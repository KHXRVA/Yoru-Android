// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_ExportedChatInvite_chatInviteExported_layer185 extends TLGen_ExportedChatInvite_chatInviteExported {
    public static final int constructor = 0xab4a819;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~(FLAG_9 | FLAG_10);
        revoked = hasFlag(flags, FLAG_0);
        permanent = hasFlag(flags, FLAG_5);
        request_needed = hasFlag(flags, FLAG_6);
        link = stream.readString(exception);
        admin_id = stream.readInt64(exception);
        date = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_4)) {
            start_date = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            expire_date = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            usage_limit = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            usage = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_7)) {
            requested = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_8)) {
            title = stream.readString(exception);
        }
    }
}
