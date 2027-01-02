// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Update_updateQuickReplies extends TLGen_Update {
    public static final int constructor = 0xf9470ab2;

    public ArrayList<TLGen_QuickReply> quick_replies = new ArrayList<>();

    @Override
    public String getName() {
        return "updateQuickReplies";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        quick_replies = Vector.deserialize(stream, TLGen_QuickReply::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, quick_replies);
    }
}
