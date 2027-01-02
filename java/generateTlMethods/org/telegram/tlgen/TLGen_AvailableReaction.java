// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public final class TLGen_AvailableReaction extends TLObject {
    public static final int constructor = 0xc077ec01;

    private int flags;
    public boolean inactive;
    public boolean premium;
    public String reaction;
    public String title;
    public TLRPC.Document static_icon;
    public TLRPC.Document appear_animation;
    public TLRPC.Document select_animation;
    public TLRPC.Document activate_animation;
    public TLRPC.Document effect_animation;
    public TLRPC.Document around_animation;
    public TLRPC.Document center_icon;
    public int positionInList;

    public static TLGen_AvailableReaction TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_AvailableReaction result = TLGen_AvailableReaction.constructor != constructor ? null : new TLGen_AvailableReaction();
        return TLdeserialize("availableReaction", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "availableReaction";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        inactive = hasFlag(flags, FLAG_0);
        premium = hasFlag(flags, FLAG_2);
        reaction = stream.readString(exception);
        title = stream.readString(exception);
        static_icon = TLRPC.Document.TLdeserialize(stream, stream.readInt32(exception), exception);
        appear_animation = TLRPC.Document.TLdeserialize(stream, stream.readInt32(exception), exception);
        select_animation = TLRPC.Document.TLdeserialize(stream, stream.readInt32(exception), exception);
        activate_animation = TLRPC.Document.TLdeserialize(stream, stream.readInt32(exception), exception);
        effect_animation = TLRPC.Document.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_1)) {
            around_animation = TLRPC.Document.TLdeserialize(stream, stream.readInt32(exception), exception);
            center_icon = TLRPC.Document.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, inactive);
        flags = setFlag(flags, FLAG_2, premium);
        stream.writeInt32(flags);
        stream.writeString(reaction);
        stream.writeString(title);
        static_icon.serializeToStream(stream);
        appear_animation.serializeToStream(stream);
        select_animation.serializeToStream(stream);
        activate_animation.serializeToStream(stream);
        effect_animation.serializeToStream(stream);
        if (hasFlag(flags, FLAG_1)) {
            around_animation.serializeToStream(stream);
            center_icon.serializeToStream(stream);
        }
    }
}
