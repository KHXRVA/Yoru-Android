// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_messages_SponsoredMessages_sponsoredMessagesEmpty extends TLGen_messages_SponsoredMessages {
    public static final int constructor = 0x1839490f;

    @Override
    public String getName() {
        return "messages.sponsoredMessagesEmpty";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
