package com.example.androidrecepti.ui.profile;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;

import com.example.androidrecepti.data.remote.firestore.FirestoreProfileImageManager;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/** Decodes a sampled image and stores a small JPEG, without preserving metadata. */
public final class ProfileImageProcessor {

    private static final int MAX_DIMENSION = 512;

    private ProfileImageProcessor() {
    }

    public static byte[] compress(ContentResolver resolver, Uri uri) throws IOException {
        BitmapFactory.Options bounds = new BitmapFactory.Options();
        bounds.inJustDecodeBounds = true;
        try (InputStream stream = open(resolver, uri)) {
            BitmapFactory.decodeStream(stream, null, bounds);
        }

        if (bounds.outWidth <= 0 || bounds.outHeight <= 0) {
            throw new IOException("Unsupported image.");
        }

        int sample = 1;
        int largest = Math.max(bounds.outWidth, bounds.outHeight);
        while (largest / sample > MAX_DIMENSION * 2) {
            sample *= 2;
        }

        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = sample;
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;

        Bitmap bitmap;
        try (InputStream stream = open(resolver, uri)) {
            bitmap = BitmapFactory.decodeStream(stream, null, options);
        }
        if (bitmap == null) {
            throw new IOException("Cannot decode image.");
        }

        // Normalize orientation reported by cameras, when EXIF is available.
        int orientation = ExifInterface.ORIENTATION_NORMAL;
        try (InputStream stream = open(resolver, uri)) {
            orientation = new ExifInterface(stream).getAttributeInt(
                    ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL);
        } catch (IOException | RuntimeException ignored) {
            // Not every supported source format has EXIF metadata.
        }

        bitmap = orient(bitmap, orientation);
        bitmap = resize(bitmap, MAX_DIMENSION);

        // JPEG cannot keep transparency. Use a white background rather than black.
        if (bitmap.hasAlpha()) {
            Bitmap opaque = Bitmap.createBitmap(
                    bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(opaque);
            canvas.drawColor(Color.WHITE);
            canvas.drawBitmap(bitmap, 0, 0, null);
            opaque.setHasAlpha(false);
            bitmap.recycle();
            bitmap = opaque;
        }

        try {
            while (true) {
                for (int quality = 85; quality >= 35; quality -= 10) {
                    ByteArrayOutputStream output = new ByteArrayOutputStream();
                    if (!bitmap.compress(Bitmap.CompressFormat.JPEG, quality, output)) {
                        throw new IOException("Cannot encode image.");
                    }
                    if (output.size() <= FirestoreProfileImageManager.MAX_IMAGE_BYTES) {
                        return output.toByteArray();
                    }
                }

                int size = Math.max(bitmap.getWidth(), bitmap.getHeight());
                if (size <= 128) {
                    throw new IOException("Image is too large.");
                }
                bitmap = resize(bitmap, Math.max(128, size * 3 / 4));
            }
        } finally {
            bitmap.recycle();
        }
    }

    public static Bitmap decodeStoredImage(byte[] bytes) {
        if (bytes == null || bytes.length == 0
                || bytes.length > FirestoreProfileImageManager.MAX_IMAGE_BYTES) {
            return null;
        }

        BitmapFactory.Options bounds = new BitmapFactory.Options();
        bounds.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bytes, 0, bytes.length, bounds);

        // Do not allocate an oversized bitmap from an untrusted remote document.
        if (bounds.outWidth <= 0 || bounds.outHeight <= 0
                || bounds.outWidth > MAX_DIMENSION || bounds.outHeight > MAX_DIMENSION
                || !"image/jpeg".equals(bounds.outMimeType)) {
            return null;
        }

        return BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
    }

    private static InputStream open(ContentResolver resolver, Uri uri) throws IOException {
        InputStream stream = resolver.openInputStream(uri);
        if (stream == null) {
            throw new IOException("Cannot open image.");
        }
        return stream;
    }

    private static Bitmap resize(Bitmap original, int maxDimension) {
        int width = original.getWidth();
        int height = original.getHeight();
        int largest = Math.max(width, height);
        if (largest <= maxDimension) {
            return original;
        }

        float scale = (float) maxDimension / largest;
        Bitmap resized = Bitmap.createScaledBitmap(original,
                Math.max(1, Math.round(width * scale)),
                Math.max(1, Math.round(height * scale)), true);
        if (resized != original) {
            original.recycle();
        }
        return resized;
    }

    private static Bitmap orient(Bitmap original, int orientation) {
        Matrix matrix = new Matrix();
        switch (orientation) {
            case ExifInterface.ORIENTATION_FLIP_HORIZONTAL:
                matrix.setScale(-1, 1);
                break;
            case ExifInterface.ORIENTATION_ROTATE_180:
                matrix.setRotate(180);
                break;
            case ExifInterface.ORIENTATION_FLIP_VERTICAL:
                matrix.setScale(1, -1);
                break;
            case ExifInterface.ORIENTATION_TRANSPOSE:
                matrix.setRotate(90);
                matrix.postScale(-1, 1);
                break;
            case ExifInterface.ORIENTATION_ROTATE_90:
                matrix.setRotate(90);
                break;
            case ExifInterface.ORIENTATION_TRANSVERSE:
                matrix.setRotate(-90);
                matrix.postScale(-1, 1);
                break;
            case ExifInterface.ORIENTATION_ROTATE_270:
                matrix.setRotate(-90);
                break;
            default:
                return original;
        }
        Bitmap result = Bitmap.createBitmap(original, 0, 0,
                original.getWidth(), original.getHeight(), matrix, true);
        if (result != original) {
            original.recycle();
        }
        return result;
    }
}
