// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

public final class TLGen_PageCaption extends TLObject {
    public static final int constructor = 0x6f747657;

    public TL_iv.RichText text;
    public TL_iv.RichText credit;

    public static TLGen_PageCaption TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_PageCaption result = TLGen_PageCaption.constructor != constructor ? null : new TLGen_PageCaption();
        return TLdeserialize("pageCaption", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "pageCaption";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        text = TL_iv.RichText.TLdeserialize(stream, stream.readInt32(exception), exception);
        credit = TL_iv.RichText.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        text.serializeToStream(stream);
        credit.serializeToStream(stream);
    }
}
