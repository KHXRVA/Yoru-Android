// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_upload_CdnFile extends TLObject {
    public static TLGen_upload_CdnFile TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("upload.CdnFile", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_upload_CdnFile fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_upload_CdnFile_cdnFile.constructor:
                return new TLGen_upload_CdnFile_cdnFile();
            case TLGen_upload_CdnFile_cdnFileReuploadNeeded.constructor:
                return new TLGen_upload_CdnFile_cdnFileReuploadNeeded();
        }
        return null;
    }
}
