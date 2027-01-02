// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_help_PeerColorSet_peerColorProfileSet extends TLGen_help_PeerColorSet {
    public static final int constructor = 0x767d61eb;

    public ArrayList<Integer> palette_colors = new ArrayList<>();
    public ArrayList<Integer> bg_colors = new ArrayList<>();
    public ArrayList<Integer> story_colors = new ArrayList<>();

    @Override
    public String getName() {
        return "help.peerColorProfileSet";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        palette_colors = Vector.deserializeInt(stream, exception);
        bg_colors = Vector.deserializeInt(stream, exception);
        story_colors = Vector.deserializeInt(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serializeInt(stream, palette_colors);
        Vector.serializeInt(stream, bg_colors);
        Vector.serializeInt(stream, story_colors);
    }
}
