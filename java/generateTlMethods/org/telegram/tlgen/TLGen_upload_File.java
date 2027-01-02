// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_upload_File extends TLObject {
    public static TLGen_upload_File TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("upload.File", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_upload_File fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_upload_File_file.constructor:
                return new TLGen_upload_File_file();
            case TLGen_upload_File_fileCdnRedirect.constructor:
                return new TLGen_upload_File_fileCdnRedirect();
        }
        return null;
    }
}
