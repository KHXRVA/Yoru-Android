// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_InputChatPhoto_inputChatUploadedPhoto extends TLGen_InputChatPhoto {
    public static final int constructor = 0xbdcdaec0;

    public int flags;
    public TLGen_InputFile file;
    public TLGen_InputFile video;
    public double video_start_ts;
    public TLRPC.VideoSize video_emoji_markup;

    @Override
    public String getName() {
        return "inputChatUploadedPhoto";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            file = TLGen_InputFile.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            video = TLGen_InputFile.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            video_start_ts = stream.readDouble(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            video_emoji_markup = TLRPC.VideoSize.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            file.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_1)) {
            video.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeDouble(video_start_ts);
        }
        if (hasFlag(flags, FLAG_3)) {
            video_emoji_markup.serializeToStream(stream);
        }
    }
}
