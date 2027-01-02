// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public final class TLGen_TodoItem extends TLObject {
    public static final int constructor = 0xcba9a52f;

    public int id;
    public TLRPC.TL_textWithEntities title;

    public static TLGen_TodoItem TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_TodoItem result = TLGen_TodoItem.constructor != constructor ? null : new TLGen_TodoItem();
        return TLdeserialize("todoItem", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "todoItem";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt32(exception);
        title = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(id);
        title.serializeToStream(stream);
    }
}
