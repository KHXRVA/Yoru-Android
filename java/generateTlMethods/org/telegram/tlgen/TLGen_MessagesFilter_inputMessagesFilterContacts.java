// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessagesFilter_inputMessagesFilterContacts extends TLGen_MessagesFilter {
    public static final int constructor = 0xe062db83;

    @Override
    public String getName() {
        return "inputMessagesFilterContacts";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
