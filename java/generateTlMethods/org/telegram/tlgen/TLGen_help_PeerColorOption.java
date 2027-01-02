// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_help_PeerColorOption extends TLObject {
    public static final int constructor = 0xadec6ebe;

    public int flags;
    public boolean hidden;
    public int color_id;
    public TLGen_help_PeerColorSet colors;
    public TLGen_help_PeerColorSet dark_colors;
    public int channel_min_level;
    public int group_min_level;

    public static TLGen_help_PeerColorOption TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_help_PeerColorOption result = TLGen_help_PeerColorOption.constructor != constructor ? null : new TLGen_help_PeerColorOption();
        return TLdeserialize("help.peerColorOption", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "help.peerColorOption";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        hidden = hasFlag(flags, FLAG_0);
        color_id = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_1)) {
            colors = TLGen_help_PeerColorSet.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            dark_colors = TLGen_help_PeerColorSet.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            channel_min_level = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            group_min_level = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, hidden);
        stream.writeInt32(flags);
        stream.writeInt32(color_id);
        if (hasFlag(flags, FLAG_1)) {
            colors.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_2)) {
            dark_colors.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeInt32(channel_min_level);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeInt32(group_min_level);
        }
    }
}
