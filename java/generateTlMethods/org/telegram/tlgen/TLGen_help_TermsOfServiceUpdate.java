// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_help_TermsOfServiceUpdate extends TLObject {
    public static TLGen_help_TermsOfServiceUpdate TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("help.TermsOfServiceUpdate", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_help_TermsOfServiceUpdate fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_help_TermsOfServiceUpdate_termsOfServiceUpdate.constructor:
                return new TLGen_help_TermsOfServiceUpdate_termsOfServiceUpdate();
            case TLGen_help_TermsOfServiceUpdate_termsOfServiceUpdateEmpty.constructor:
                return new TLGen_help_TermsOfServiceUpdate_termsOfServiceUpdateEmpty();
        }
        return null;
    }
}
