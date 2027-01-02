// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_MessageExtendedMedia_messageExtendedMediaPreview extends TLGen_MessageExtendedMedia {
    public static final int constructor = 0xad628cc8;

    public int flags;
    public int w;
    public int h;
    public TLRPC.PhotoSize thumb;
    public int video_duration;

    @Override
    public String getName() {
        return "messageExtendedMediaPreview";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            w = stream.readInt32(exception);
            h = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            thumb = TLRPC.PhotoSize.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            video_duration = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(w);
            stream.writeInt32(h);
        }
        if (hasFlag(flags, FLAG_1)) {
            thumb.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt32(video_duration);
        }
    }
}
