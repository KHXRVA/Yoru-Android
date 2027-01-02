// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateNewEncryptedMessage extends TLGen_Update {
    public static final int constructor = 0x12bcbd9a;

    public TLGen_EncryptedMessage message;
    public int qts;

    @Override
    public String getName() {
        return "updateNewEncryptedMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        message = TLGen_EncryptedMessage.TLdeserialize(stream, stream.readInt32(exception), exception);
        qts = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        message.serializeToStream(stream);
        stream.writeInt32(qts);
    }
}
