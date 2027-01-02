// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_stories_Albums_albumsNotModified extends TLGen_stories_Albums {
    public static final int constructor = 0x564edaeb;

    @Override
    public String getName() {
        return "stories.albumsNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
