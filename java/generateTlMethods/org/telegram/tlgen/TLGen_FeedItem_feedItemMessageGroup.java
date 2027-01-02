// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_FeedItem_feedItemMessageGroup extends TLGen_FeedItem {
    public static final int constructor = 0x652f4c71;

    public ArrayList<TLRPC.Message> messages = new ArrayList<>();

    @Override
    public String getName() {
        return "feedItemMessageGroup";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        messages = Vector.deserialize(stream, TLRPC.Message::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, messages);
    }
}
