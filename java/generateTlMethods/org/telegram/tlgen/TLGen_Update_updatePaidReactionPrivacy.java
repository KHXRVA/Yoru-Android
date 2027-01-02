// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_stars;

public final class TLGen_Update_updatePaidReactionPrivacy extends TLGen_Update {
    public static final int constructor = 0x8b725fce;

    public TL_stars.PaidReactionPrivacy privacy;

    @Override
    public String getName() {
        return "updatePaidReactionPrivacy";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        privacy = TL_stars.PaidReactionPrivacy.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        privacy.serializeToStream(stream);
    }
}
