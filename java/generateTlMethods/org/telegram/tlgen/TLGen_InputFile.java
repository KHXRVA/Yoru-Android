// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputFile extends TLObject {
    public long id;
    public int parts;
    public String name;
    public String md5_checksum;

    public static TLGen_InputFile TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputFile", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputFile fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputFile_inputFile.constructor:
                return new TLGen_InputFile_inputFile();
            case TLGen_InputFile_inputFileBig.constructor:
                return new TLGen_InputFile_inputFileBig();
            case TLGen_InputFile_inputFileStoryDocument.constructor:
                return new TLGen_InputFile_inputFileStoryDocument();
        }
        return null;
    }
}
