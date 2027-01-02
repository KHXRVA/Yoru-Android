// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_WidgetQueryType extends TLObject {
    public static TLGen_WidgetQueryType TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("WidgetQueryType", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_WidgetQueryType fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_WidgetQueryType_widgetQueryTypeData.constructor:
                return new TLGen_WidgetQueryType_widgetQueryTypeData();
            case TLGen_WidgetQueryType_widgetQueryTypeSentTransaction.constructor:
                return new TLGen_WidgetQueryType_widgetQueryTypeSentTransaction();
            case TLGen_WidgetQueryType_widgetQueryTypeSignData.constructor:
                return new TLGen_WidgetQueryType_widgetQueryTypeSignData();
        }
        return null;
    }
}
