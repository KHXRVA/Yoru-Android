// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_phone_getGroupCallChainBlocks extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xee9f88a6;

    public TLGen_InputGroupCall call;
    public int sub_chain_id;
    public int offset;
    public int limit;

    @Override
    public String getName() {
        return "phone.getGroupCallChainBlocks";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        call.serializeToStream(stream);
        stream.writeInt32(sub_chain_id);
        stream.writeInt32(offset);
        stream.writeInt32(limit);
    }
}
