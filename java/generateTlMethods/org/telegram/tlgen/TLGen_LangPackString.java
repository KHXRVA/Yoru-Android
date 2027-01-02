// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_LangPackString extends TLObject {
    public String key;
    public String zero_value;
    public String one_value;
    public String two_value;
    public String few_value;
    public String many_value;
    public String other_value;
    public String value;

    public static TLGen_LangPackString TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("LangPackString", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_LangPackString fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_LangPackString_langPackString.constructor:
                return new TLGen_LangPackString_langPackString();
            case TLGen_LangPackString_langPackStringDeleted.constructor:
                return new TLGen_LangPackString_langPackStringDeleted();
            case TLGen_LangPackString_langPackStringPluralized.constructor:
                return new TLGen_LangPackString_langPackStringPluralized();
        }
        return null;
    }
}
