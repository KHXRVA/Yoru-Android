// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_InputWalletCardSticker extends TLObject {
    public static final int constructor = 0x57df45a7;

    public TLGen_MediaAreaCoordinates coordinates;
    public String nft_address;

    public static TLGen_InputWalletCardSticker TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_InputWalletCardSticker result = TLGen_InputWalletCardSticker.constructor != constructor ? null : new TLGen_InputWalletCardSticker();
        return TLdeserialize("inputWalletCardSticker", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "inputWalletCardSticker";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        coordinates = TLGen_MediaAreaCoordinates.TLdeserialize(stream, stream.readInt32(exception), exception);
        nft_address = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        coordinates.serializeToStream(stream);
        stream.writeString(nft_address);
    }
}
