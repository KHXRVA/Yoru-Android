// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getSearchResultsCalendar extends TLMethod<TLGen_messages_SearchResultsCalendar> {
    public static final int constructor = 0x6aa3f6bd;

    private int flags;
    public TLGen_InputPeer peer;
    public TLGen_InputPeer saved_peer_id;
    public TLGen_MessagesFilter filter;
    public int offset_id;
    public int offset_date;

    @Override
    public String getName() {
        return "messages.getSearchResultsCalendar";
    }

    @Override
    public TLGen_messages_SearchResultsCalendar deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_SearchResultsCalendar.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, saved_peer_id != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_2)) {
            saved_peer_id.serializeToStream(stream);
        }
        filter.serializeToStream(stream);
        stream.writeInt32(offset_id);
        stream.writeInt32(offset_date);
    }
}
