// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_MessageAction_messageActionSetChatWallPaper_layer166 extends TLGen_MessageAction_messageActionSetChatWallPaper {
    public static final int constructor = 0xbc44a927;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        wallpaper = TLGen_WallPaper.TLdeserialize(stream, stream.readInt32(exception), exception);
    }
}
