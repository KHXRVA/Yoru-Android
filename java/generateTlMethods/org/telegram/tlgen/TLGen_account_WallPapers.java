// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_account_WallPapers extends TLObject {
    public static TLGen_account_WallPapers TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("account.WallPapers", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_account_WallPapers fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_account_WallPapers_wallPapers.constructor:
                return new TLGen_account_WallPapers_wallPapers();
            case TLGen_account_WallPapers_wallPapersNotModified.constructor:
                return new TLGen_account_WallPapers_wallPapersNotModified();
        }
        return null;
    }
}
