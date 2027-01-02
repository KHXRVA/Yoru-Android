// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_ShareThemeBackdrops_shareThemeBackdrops extends TLGen_ShareThemeBackdrops {
    public static final int constructor = 0xaaeadce0;

    public int hash;
    public ArrayList<TLGen_ShareThemeBackdropOption> backdrops = new ArrayList<>();

    @Override
    public String getName() {
        return "shareThemeBackdrops";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        hash = stream.readInt32(exception);
        backdrops = Vector.deserialize(stream, TLGen_ShareThemeBackdropOption::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(hash);
        Vector.serialize(stream, backdrops);
    }
}
