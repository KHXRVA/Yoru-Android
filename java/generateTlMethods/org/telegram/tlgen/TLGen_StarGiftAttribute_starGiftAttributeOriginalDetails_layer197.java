// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.messenger.utils.tlutils.TLPeerHelper;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;

final class TLGen_StarGiftAttribute_starGiftAttributeOriginalDetails_layer197 extends TLGen_StarGiftAttribute_starGiftAttributeOriginalDetails {
    public static final int constructor = 0xc02c4f4b;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            sender_id = TLPeerHelper.ofUser(stream.readInt64(exception));
        }
        recipient_id = TLPeerHelper.ofUser(stream.readInt64(exception));
        date = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_1)) {
            message = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }
}
