// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_getSavedStarGifts extends TLMethod<TLGen_payments_SavedStarGifts> {
    public static final int constructor = 0xa319e569;

    public int flags;
    public boolean exclude_unsaved;
    public boolean exclude_saved;
    public boolean exclude_unlimited;
    public boolean exclude_unique;
    public boolean sort_by_value;
    public boolean exclude_upgradable;
    public boolean exclude_unupgradable;
    public boolean peer_color_available;
    public boolean exclude_hosted;
    public TLGen_InputPeer peer;
    public int collection_id;
    public String offset;
    public int limit;

    @Override
    public String getName() {
        return "payments.getSavedStarGifts";
    }

    @Override
    public TLGen_payments_SavedStarGifts deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_SavedStarGifts.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, exclude_unsaved);
        flags = setFlag(flags, FLAG_1, exclude_saved);
        flags = setFlag(flags, FLAG_2, exclude_unlimited);
        flags = setFlag(flags, FLAG_4, exclude_unique);
        flags = setFlag(flags, FLAG_5, sort_by_value);
        flags = setFlag(flags, FLAG_7, exclude_upgradable);
        flags = setFlag(flags, FLAG_8, exclude_unupgradable);
        flags = setFlag(flags, FLAG_9, peer_color_available);
        flags = setFlag(flags, FLAG_10, exclude_hosted);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_6)) {
            stream.writeInt32(collection_id);
        }
        stream.writeString(offset);
        stream.writeInt32(limit);
    }
}
