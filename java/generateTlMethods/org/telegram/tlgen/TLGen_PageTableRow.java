// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_PageTableRow extends TLObject {
    public static final int constructor = 0xe0c0c5e5;

    public ArrayList<TLGen_PageTableCell> cells = new ArrayList<>();

    public static TLGen_PageTableRow TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_PageTableRow result = TLGen_PageTableRow.constructor != constructor ? null : new TLGen_PageTableRow();
        return TLdeserialize("pageTableRow", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "pageTableRow";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        cells = Vector.deserialize(stream, TLGen_PageTableCell::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, cells);
    }
}
