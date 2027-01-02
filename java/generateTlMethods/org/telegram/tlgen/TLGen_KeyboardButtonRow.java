// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_keyboard;

import java.util.ArrayList;

public final class TLGen_KeyboardButtonRow extends TLObject {
    public static final int constructor = 0x77608b83;

    public ArrayList<TL_keyboard.KeyboardButton> buttons = new ArrayList<>();

    public static TLGen_KeyboardButtonRow TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_KeyboardButtonRow result = TLGen_KeyboardButtonRow.constructor != constructor ? null : new TLGen_KeyboardButtonRow();
        return TLdeserialize("keyboardButtonRow", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "keyboardButtonRow";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        buttons = Vector.deserialize(stream, TL_keyboard.KeyboardButton::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, buttons);
    }
}
