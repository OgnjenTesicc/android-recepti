package com.example.androidrecepti.ui.profile;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import com.example.androidrecepti.data.remote.firestore.FirestoreProfileImageManager;

import org.junit.Test;
import org.junit.runner.RunWith;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;

import static org.junit.Assert.*;

@RunWith(AndroidJUnit4.class)
public class ProfileImageProcessorTest {

    @Test
    public void largeImageIsReducedAndEncoded() throws Exception {
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        File file = File.createTempFile("profile-test-", ".png", context.getCacheDir());
        Bitmap source = Bitmap.createBitmap(1600, 1000, Bitmap.Config.ARGB_8888);
        source.eraseColor(Color.BLUE);

        try {
            try (FileOutputStream output = new FileOutputStream(file)) {
                assertTrue(source.compress(Bitmap.CompressFormat.PNG, 100, output));
            }

            byte[] encoded = ProfileImageProcessor.compress(
                    context.getContentResolver(), Uri.fromFile(file));
            assertTrue(encoded.length > 0);
            assertTrue(encoded.length <= FirestoreProfileImageManager.MAX_IMAGE_BYTES);
            Bitmap result = ProfileImageProcessor.decodeStoredImage(encoded);
            assertNotNull(result);
            try {
                assertEquals(512, result.getWidth());
                assertEquals(320, result.getHeight());
            } finally {
                result.recycle();
            }
        } finally {
            source.recycle();
            file.delete();
        }
    }

    @Test
    public void invalidAndOversizedBytesAreRejected() {
        assertNull(ProfileImageProcessor.decodeStoredImage(null));
        assertNull(ProfileImageProcessor.decodeStoredImage(new byte[0]));
        assertNull(ProfileImageProcessor.decodeStoredImage(new byte[]{1, 2, 3}));
        assertNull(ProfileImageProcessor.decodeStoredImage(
                new byte[FirestoreProfileImageManager.MAX_IMAGE_BYTES + 1]));
    }

    @Test
    public void oversizedRemoteDimensionsAreRejected() {
        Bitmap bitmap = Bitmap.createBitmap(800, 800, Bitmap.Config.ARGB_8888);
        try {
            ByteArrayOutputStream output = new ByteArrayOutputStream();
            assertTrue(bitmap.compress(Bitmap.CompressFormat.JPEG, 50, output));
            assertNull(ProfileImageProcessor.decodeStoredImage(output.toByteArray()));
        } finally {
            bitmap.recycle();
        }
    }
}
