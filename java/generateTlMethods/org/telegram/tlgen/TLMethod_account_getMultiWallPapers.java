// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_account_getMultiWallPapers extends TLMethod<Vector<TLGen_WallPaper>> {
    public static final int constructor = 0x65ad71dc;

    public ArrayList<TLGen_InputWallPaper> wallpapers = new ArrayList<>();

    @Override
    public String getName() {
        return "account.getMultiWallPapers";
    }

    @Override
    public Vector<TLGen_WallPaper> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLGen_WallPaper::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, wallpapers);
    }
}
