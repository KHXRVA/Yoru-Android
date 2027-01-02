// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_MessageAction_messageActionSetChatWallPaper extends TLGen_MessageAction {
    public static final int constructor = 0x5060a3f4;

    public boolean same;
    public boolean for_both;

    @Override
    public String getName() {
        return "messageActionSetChatWallPaper";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        same = hasFlag(flags, FLAG_0);
        for_both = hasFlag(flags, FLAG_1);
        wallpaper = TLGen_WallPaper.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, same);
        flags = setFlag(flags, FLAG_1, for_both);
        stream.writeInt32(flags);
        wallpaper.serializeToStream(stream);
    }
}
