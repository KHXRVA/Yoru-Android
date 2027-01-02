// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public final class TLGen_PendingSuggestion extends TLObject {
    public static final int constructor = 0xe7e82e12;

    public String suggestion;
    public TLRPC.TL_textWithEntities title;
    public TLRPC.TL_textWithEntities description;
    public String url;

    public static TLGen_PendingSuggestion TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_PendingSuggestion result = TLGen_PendingSuggestion.constructor != constructor ? null : new TLGen_PendingSuggestion();
        return TLdeserialize("pendingSuggestion", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "pendingSuggestion";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        suggestion = stream.readString(exception);
        title = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        description = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        url = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(suggestion);
        title.serializeToStream(stream);
        description.serializeToStream(stream);
        stream.writeString(url);
    }
}
