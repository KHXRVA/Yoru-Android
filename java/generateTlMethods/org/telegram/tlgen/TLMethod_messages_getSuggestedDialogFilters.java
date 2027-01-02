// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

public final class TLMethod_messages_getSuggestedDialogFilters extends TLMethod<Vector<TLGen_DialogFilterSuggested>> {
    public static final int constructor = 0xa29cd42c;

    @Override
    public String getName() {
        return "messages.getSuggestedDialogFilters";
    }

    @Override
    public Vector<TLGen_DialogFilterSuggested> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLGen_DialogFilterSuggested::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
