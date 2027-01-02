// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_messages_QuickReplies_quickRepliesNotModified extends TLGen_messages_QuickReplies {
    public static final int constructor = 0x5f91eb5b;

    @Override
    public String getName() {
        return "messages.quickRepliesNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
