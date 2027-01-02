// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;

import java.util.ArrayList;

public final class TLMethod_wallet_setCardStickers extends TLMethod<TL_wallet.card> {
    public static final int constructor = 0x68509ac;

    private int flags;
    public ArrayList<TLGen_InputWalletCardSticker> stickers = new ArrayList<>();
    public String bg_nft_address;

    @Override
    public String getName() {
        return "wallet.setCardStickers";
    }

    @Override
    public TL_wallet.card deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TL_wallet.card.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, bg_nft_address != null);
        stream.writeInt32(flags);
        Vector.serialize(stream, stickers);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(bg_nft_address);
        }
    }
}
