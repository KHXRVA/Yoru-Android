// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

final class TLGen_ChatInvite_chatInvite_layer185 extends TLGen_ChatInvite_chatInvite {
    public static final int constructor = 0xcde0ec40;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~(FLAG_10 | FLAG_11 | FLAG_12 | FLAG_13);
        channel = hasFlag(flags, FLAG_0);
        broadcast = hasFlag(flags, FLAG_1);
        isPublic = hasFlag(flags, FLAG_2);
        megagroup = hasFlag(flags, FLAG_3);
        request_needed = hasFlag(flags, FLAG_6);
        verified = hasFlag(flags, FLAG_7);
        scam = hasFlag(flags, FLAG_8);
        fake = hasFlag(flags, FLAG_9);
        title = stream.readString(exception);
        if (hasFlag(flags, FLAG_5)) {
            about = stream.readString(exception);
        }
        photo = TLRPC.Photo.TLdeserialize(stream, stream.readInt32(exception), exception);
        participants_count = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_4)) {
            participants = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
        }
        color = stream.readInt32(exception);
    }
}
