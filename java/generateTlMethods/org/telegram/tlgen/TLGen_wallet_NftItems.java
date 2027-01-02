// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;

import java.util.ArrayList;

public final class TLGen_wallet_NftItems extends TLObject {
    public static final int constructor = 0x794d486f;

    private int flags;
    public ArrayList<TL_wallet.nftItem> items = new ArrayList<>();
    public String next_offset;

    public static TLGen_wallet_NftItems TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_wallet_NftItems result = TLGen_wallet_NftItems.constructor != constructor ? null : new TLGen_wallet_NftItems();
        return TLdeserialize("wallet.nftItems", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "wallet.nftItems";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        items = Vector.deserialize(stream, TL_wallet.nftItem::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_0)) {
            next_offset = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, next_offset != null);
        stream.writeInt32(flags);
        Vector.serialize(stream, items);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(next_offset);
        }
    }
}
