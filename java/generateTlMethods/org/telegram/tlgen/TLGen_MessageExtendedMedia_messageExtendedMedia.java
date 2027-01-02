// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_MessageExtendedMedia_messageExtendedMedia extends TLGen_MessageExtendedMedia {
    public static final int constructor = 0xee479c64;

    public TLRPC.MessageMedia media;

    @Override
    public String getName() {
        return "messageExtendedMedia";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        media = TLRPC.MessageMedia.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        media.serializeToStream(stream);
    }
}
