// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public final class TLGen_SavedReactionTag extends TLObject {
    public static final int constructor = 0xcb6ff828;

    public int flags;
    public TLRPC.Reaction reaction;
    public String title;
    public int count;
    public long hash;

    public static TLGen_SavedReactionTag TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_SavedReactionTag result = TLGen_SavedReactionTag.constructor != constructor ? null : new TLGen_SavedReactionTag();
        return TLdeserialize("savedReactionTag", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "savedReactionTag";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        reaction = TLRPC.Reaction.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_0)) {
            title = stream.readString(exception);
        }
        count = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        reaction.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(title);
        }
        stream.writeInt32(count);
    }
}
