// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_JSONValue extends TLObject {
    public static TLGen_JSONValue TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("JSONValue", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_JSONValue fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_JSONValue_jsonArray.constructor:
                return new TLGen_JSONValue_jsonArray();
            case TLGen_JSONValue_jsonBool.constructor:
                return new TLGen_JSONValue_jsonBool();
            case TLGen_JSONValue_jsonNull.constructor:
                return new TLGen_JSONValue_jsonNull();
            case TLGen_JSONValue_jsonNumber.constructor:
                return new TLGen_JSONValue_jsonNumber();
            case TLGen_JSONValue_jsonObject.constructor:
                return new TLGen_JSONValue_jsonObject();
            case TLGen_JSONValue_jsonString.constructor:
                return new TLGen_JSONValue_jsonString();
        }
        return null;
    }
}
