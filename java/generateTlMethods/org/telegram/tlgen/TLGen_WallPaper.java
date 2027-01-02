// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public abstract class TLGen_WallPaper extends TLObject {
    public long id;
    public int flags;
    public boolean creator;
    public boolean isDefault;
    public boolean pattern;
    public boolean dark;
    public long access_hash;
    public String slug;
    public TLRPC.Document document;
    public TLGen_WallPaperSettings settings;
    public String uploadingImage;
    public android.graphics.Bitmap stripedThumb;
    public android.graphics.drawable.Drawable thumbDrawable;

    public static TLGen_WallPaper TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("WallPaper", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_WallPaper fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_WallPaper_wallPaper.constructor:
                return new TLGen_WallPaper_wallPaper();
            case TLRPC.TL_wallPaper_layer94.constructor:
                return new TLRPC.TL_wallPaper_layer94();
            case TLGen_WallPaper_wallPaperNoFile.constructor:
                return new TLGen_WallPaper_wallPaperNoFile();
            case TLRPC.TL_wallPaperNoFile_layer128.constructor:
                return new TLRPC.TL_wallPaperNoFile_layer128();
        }
        return null;
    }
}
