// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_phone_deleteGroupCallMessages extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xf64f54f7;

    private int flags;
    public boolean report_spam;
    public TLGen_InputGroupCall call;
    public ArrayList<Integer> messages = new ArrayList<>();

    @Override
    public String getName() {
        return "phone.deleteGroupCallMessages";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, report_spam);
        stream.writeInt32(flags);
        call.serializeToStream(stream);
        Vector.serializeInt(stream, messages);
    }
}
