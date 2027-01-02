// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;

public final class TLGen_wallet_CardSticker extends TLObject {
    public static final int constructor = 0xf3010cba;

    public TLGen_MediaAreaCoordinates coordinates;
    public TL_wallet.nftItem nft;

    public static TLGen_wallet_CardSticker TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_wallet_CardSticker result = TLGen_wallet_CardSticker.constructor != constructor ? null : new TLGen_wallet_CardSticker();
        return TLdeserialize("wallet.cardSticker", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "wallet.cardSticker";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        coordinates = TLGen_MediaAreaCoordinates.TLdeserialize(stream, stream.readInt32(exception), exception);
        nft = TL_wallet.nftItem.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        coordinates.serializeToStream(stream);
        nft.serializeToStream(stream);
    }
}
