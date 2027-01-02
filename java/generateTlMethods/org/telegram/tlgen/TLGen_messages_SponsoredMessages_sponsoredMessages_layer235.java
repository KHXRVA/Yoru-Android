// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;

final class TLGen_messages_SponsoredMessages_sponsoredMessages_layer235 extends TLGen_messages_SponsoredMessages_sponsoredMessages {
    public static final int constructor = 0xffda656d;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~FLAG_3;
        if (hasFlag(flags, FLAG_0)) {
            posts_between = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            start_delay = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            between_delay = stream.readInt32(exception);
        }
        messages = Vector.deserialize(stream, TLGen_SponsoredMessage::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }
}
