// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_messages_SavedGifs_savedGifsNotModified extends TLGen_messages_SavedGifs {
    public static final int constructor = 0xe8025ca2;

    @Override
    public String getName() {
        return "messages.savedGifsNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
