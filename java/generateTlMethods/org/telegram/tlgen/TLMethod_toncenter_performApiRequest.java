// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_toncenter_performApiRequest extends TLMethod<TLGen_toncenter_ApiResponse> {
    public static final int constructor = 0x8d7bdd61;

    private int flags;
    public boolean post;
    public String endpoint;
    public String query;
    public String payload;

    @Override
    public String getName() {
        return "toncenter.performApiRequest";
    }

    @Override
    public TLGen_toncenter_ApiResponse deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_toncenter_ApiResponse.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, post);
        flags = setFlag(flags, FLAG_1, query != null);
        flags = setFlag(flags, FLAG_2, payload != null);
        stream.writeInt32(flags);
        stream.writeString(endpoint);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(query);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(payload);
        }
    }
}
