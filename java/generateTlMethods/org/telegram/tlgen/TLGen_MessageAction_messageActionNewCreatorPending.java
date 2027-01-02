// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionNewCreatorPending extends TLGen_MessageAction {
    public static final int constructor = 0xb07ed085;

    public long new_creator_id;

    @Override
    public String getName() {
        return "messageActionNewCreatorPending";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        new_creator_id = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(new_creator_id);
    }
}
