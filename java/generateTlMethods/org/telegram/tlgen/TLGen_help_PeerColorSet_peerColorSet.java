// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_help_PeerColorSet_peerColorSet extends TLGen_help_PeerColorSet {
    public static final int constructor = 0x26219a58;

    public ArrayList<Integer> colors = new ArrayList<>();

    @Override
    public String getName() {
        return "help.peerColorSet";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        colors = Vector.deserializeInt(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serializeInt(stream, colors);
    }
}
