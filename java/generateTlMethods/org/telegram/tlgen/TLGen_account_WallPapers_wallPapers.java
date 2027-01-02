// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_account_WallPapers_wallPapers extends TLGen_account_WallPapers {
    public static final int constructor = 0xcdc3858c;

    public long hash;
    public ArrayList<TLGen_WallPaper> wallpapers = new ArrayList<>();

    @Override
    public String getName() {
        return "account.wallPapers";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        hash = stream.readInt64(exception);
        wallpapers = Vector.deserialize(stream, TLGen_WallPaper::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
        Vector.serialize(stream, wallpapers);
    }
}
