// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputWallPaper extends TLObject {
    public static TLGen_InputWallPaper TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputWallPaper", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputWallPaper fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputWallPaper_inputWallPaper.constructor:
                return new TLGen_InputWallPaper_inputWallPaper();
            case TLGen_InputWallPaper_inputWallPaperNoFile.constructor:
                return new TLGen_InputWallPaper_inputWallPaperNoFile();
            case TLGen_InputWallPaper_inputWallPaperSlug.constructor:
                return new TLGen_InputWallPaper_inputWallPaperSlug();
        }
        return null;
    }
}
