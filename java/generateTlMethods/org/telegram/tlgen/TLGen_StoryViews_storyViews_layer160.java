// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;

final class TLGen_StoryViews_storyViews_layer160 extends TLGen_StoryViews_storyViews {
    public static final int constructor = 0xd36760cf;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~(FLAG_1 | FLAG_2 | FLAG_3 | FLAG_4);
        views_count = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            recent_viewers = Vector.deserializeLong(stream, exception);
        }
    }
}
