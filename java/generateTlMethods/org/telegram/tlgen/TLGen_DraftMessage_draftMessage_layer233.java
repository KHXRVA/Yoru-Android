// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

final class TLGen_DraftMessage_draftMessage_layer233 extends TLGen_DraftMessage_draftMessage {
    public static final int constructor = 0x60fe3294;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~FLAG_10;
        no_webpage = hasFlag(flags, FLAG_1);
        invert_media = hasFlag(flags, FLAG_6);
        if (hasFlag(flags, FLAG_4)) {
            reply_to = TLGen_InputReplyTo.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        message = stream.readString(exception);
        if (hasFlag(flags, FLAG_3)) {
            entities = Vector.deserialize(stream, TLRPC.MessageEntity::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_5)) {
            media = TLRPC.InputMedia.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        date = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_7)) {
            effect = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_8)) {
            suggested_post = TLGen_SuggestedPost.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_9)) {
            rich_message = TLGen_RichMessage.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }
}
