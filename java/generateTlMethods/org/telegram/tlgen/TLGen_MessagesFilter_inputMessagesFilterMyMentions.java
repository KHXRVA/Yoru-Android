// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessagesFilter_inputMessagesFilterMyMentions extends TLGen_MessagesFilter {
    public static final int constructor = 0xc1f8e69a;

    @Override
    public String getName() {
        return "inputMessagesFilterMyMentions";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
