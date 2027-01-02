// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_messages_WidgetPublicData extends TLObject {
    public int period;

    public static TLGen_messages_WidgetPublicData TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("messages.WidgetPublicData", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_messages_WidgetPublicData fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_messages_WidgetPublicData_widgetPublicData.constructor:
                return new TLGen_messages_WidgetPublicData_widgetPublicData();
            case TLGen_messages_WidgetPublicData_widgetPublicDataNotModified.constructor:
                return new TLGen_messages_WidgetPublicData_widgetPublicDataNotModified();
        }
        return null;
    }
}
