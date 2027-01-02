// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Update_updateGroupCallChainBlocks extends TLGen_Update {
    public static final int constructor = 0xa477288f;

    public TLGen_InputGroupCall call;
    public int sub_chain_id;
    public ArrayList<byte[]> blocks = new ArrayList<>();
    public int next_offset;

    @Override
    public String getName() {
        return "updateGroupCallChainBlocks";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        call = TLGen_InputGroupCall.TLdeserialize(stream, stream.readInt32(exception), exception);
        sub_chain_id = stream.readInt32(exception);
        blocks = Vector.deserializeByteArray(stream, exception);
        next_offset = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        call.serializeToStream(stream);
        stream.writeInt32(sub_chain_id);
        Vector.serializeByteArray(stream, blocks);
        stream.writeInt32(next_offset);
    }
}
