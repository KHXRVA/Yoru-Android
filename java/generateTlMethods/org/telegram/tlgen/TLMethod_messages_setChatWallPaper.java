// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_setChatWallPaper extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x8ffacae1;

    public int flags;
    public boolean for_both;
    public boolean revert;
    public TLGen_InputPeer peer;
    public TLGen_InputWallPaper wallpaper;
    public TLGen_WallPaperSettings settings;
    public int id;

    @Override
    public String getName() {
        return "messages.setChatWallPaper";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_3, for_both);
        flags = setFlag(flags, FLAG_4, revert);
        flags = setFlag(flags, FLAG_0, wallpaper != null);
        flags = setFlag(flags, FLAG_2, settings != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            wallpaper.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_2)) {
            settings.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(id);
        }
    }
}
