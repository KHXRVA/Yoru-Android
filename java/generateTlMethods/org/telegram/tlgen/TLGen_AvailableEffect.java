// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_AvailableEffect extends TLObject {
    public static final int constructor = 0x93c3e27e;

    public int flags;
    public boolean premium_required;
    public long id;
    public String emoticon;
    public long static_icon_id;
    public long effect_sticker_id;
    public long effect_animation_id;

    public static TLGen_AvailableEffect TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_AvailableEffect result = TLGen_AvailableEffect.constructor != constructor ? null : new TLGen_AvailableEffect();
        return TLdeserialize("availableEffect", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "availableEffect";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        premium_required = hasFlag(flags, FLAG_2);
        id = stream.readInt64(exception);
        emoticon = stream.readString(exception);
        if (hasFlag(flags, FLAG_0)) {
            static_icon_id = stream.readInt64(exception);
        }
        effect_sticker_id = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_1)) {
            effect_animation_id = stream.readInt64(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, premium_required);
        stream.writeInt32(flags);
        stream.writeInt64(id);
        stream.writeString(emoticon);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt64(static_icon_id);
        }
        stream.writeInt64(effect_sticker_id);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt64(effect_animation_id);
        }
    }
}
