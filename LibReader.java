package com.example.merge;

import android.content.ContentResolver;
import android.net.Uri;
import java.io.InputStream;

/** Read-only ELF header inspector. No binary patching or game-file modification. */
public final class LibReader {
    private LibReader() { }
    public static String inspect(ContentResolver resolver, Uri uri) {
        try (InputStream input = resolver.openInputStream(uri)) {
            if (input == null) return "Unable to open selected file.";
            byte[] h = new byte[5];
            int count = input.read(h);
            if (count < 5 || (h[0] & 255) != 0x7f || h[1] != 'E' || h[2] != 'L' || h[3] != 'F')
                return "ELF header not detected. Select a valid .so library.";
            String bits = h[4] == 1 ? "ELF32" : h[4] == 2 ? "ELF64" : "Unknown ELF class";
            return "ELF header detected • " + bits + "\nRead-only inspection completed. Architecture and symbol compatibility still need verification.";
        } catch (Exception e) {
            return "Could not inspect file: " + (e.getMessage() == null ? "unknown error" : e.getMessage());
        }
    }
}
