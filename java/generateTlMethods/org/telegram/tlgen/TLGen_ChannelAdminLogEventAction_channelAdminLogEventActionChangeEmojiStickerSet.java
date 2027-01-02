// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeEmojiStickerSet extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0x46d840ab;

    public TLGen_InputStickerSet prev_stickerset;
    public TLGen_InputStickerSet new_stickerset;

    @Override
    public String getName() {
        return "channelAdminLogEventActionChangeEmojiStickerSet";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        prev_stickerset = TLGen_InputStickerSet.TLdeserialize(stream, stream.readInt32(exception), exception);
        new_stickerset = TLGen_InputStickerSet.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        prev_stickerset.serializeToStream(stream);
        new_stickerset.serializeToStream(stream);
    }
}
