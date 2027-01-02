// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_help_TermsOfServiceUpdate_termsOfServiceUpdate extends TLGen_help_TermsOfServiceUpdate {
    public static final int constructor = 0x28ecf961;

    public int expires;
    public TLGen_help_TermsOfService terms_of_service;

    @Override
    public String getName() {
        return "help.termsOfServiceUpdate";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        expires = stream.readInt32(exception);
        terms_of_service = TLGen_help_TermsOfService.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(expires);
        terms_of_service.serializeToStream(stream);
    }
}
