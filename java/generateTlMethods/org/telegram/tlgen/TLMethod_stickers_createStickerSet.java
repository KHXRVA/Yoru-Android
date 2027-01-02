// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_stickers_createStickerSet extends TLMethod<TLRPC.TL_messages_stickerSet> {
    public static final int constructor = 0x9021ab67;

    private int flags;
    public boolean masks;
    public boolean emojis;
    public boolean text_color;
    public TLGen_InputUser user_id;
    public String title;
    public String short_name;
    public TLGen_InputDocument thumb;
    public ArrayList<TLRPC.TL_inputStickerSetItem> stickers = new ArrayList<>();
    public String software;

    @Override
    public String getName() {
        return "stickers.createStickerSet";
    }

    @Override
    public TLRPC.TL_messages_stickerSet deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLRPC.TL_messages_stickerSet.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, masks);
        flags = setFlag(flags, FLAG_5, emojis);
        flags = setFlag(flags, FLAG_6, text_color);
        flags = setFlag(flags, FLAG_2, thumb != null);
        flags = setFlag(flags, FLAG_3, software != null);
        stream.writeInt32(flags);
        user_id.serializeToStream(stream);
        stream.writeString(title);
        stream.writeString(short_name);
        if (hasFlag(flags, FLAG_2)) {
            thumb.serializeToStream(stream);
        }
        Vector.serialize(stream, stickers);
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(software);
        }
    }
}
