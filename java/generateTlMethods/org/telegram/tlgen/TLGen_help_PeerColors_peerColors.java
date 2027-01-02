// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_help_PeerColors_peerColors extends TLGen_help_PeerColors {
    public static final int constructor = 0xf8ed08;

    public int hash;
    public ArrayList<TLGen_help_PeerColorOption> colors = new ArrayList<>();

    @Override
    public String getName() {
        return "help.peerColors";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        hash = stream.readInt32(exception);
        colors = Vector.deserialize(stream, TLGen_help_PeerColorOption::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(hash);
        Vector.serialize(stream, colors);
    }
}
