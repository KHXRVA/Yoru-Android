// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_reportProfilePhoto extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xfa8cc6f5;

    public TLGen_InputPeer peer;
    public TLGen_InputPhoto photo_id;
    public TLGen_ReportReason reason;
    public String message;

    @Override
    public String getName() {
        return "account.reportProfilePhoto";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        photo_id.serializeToStream(stream);
        reason.serializeToStream(stream);
        stream.writeString(message);
    }
}
