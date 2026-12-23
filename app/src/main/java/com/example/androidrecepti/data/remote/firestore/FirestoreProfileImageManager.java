package com.example.androidrecepti.data.remote.firestore;

import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.Blob;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.Collections;

/**
 * Stores small profile images separately from public and private profile records.
 * The Firebase user ID is the stable document ID.
 */
public class FirestoreProfileImageManager {

    public static final int MAX_IMAGE_BYTES = 128 * 1024;

    private final FirebaseFirestore firestore = FirebaseFirestore.getInstance();

    private DocumentReference imageRef(String userId) {
        return firestore.collection(FirestoreCollections.PROFILE_IMAGES)
                .document(userId);
    }

    public Task<byte[]> getImage(String userId) {
        return imageRef(userId).get().continueWith(task -> {
            com.google.firebase.firestore.DocumentSnapshot snapshot = task.getResult();
            if (!snapshot.exists()) {
                return null;
            }

            Blob image = snapshot.getBlob("image");
            if (image == null) {
                throw new IllegalStateException("Invalid profile image.");
            }
            byte[] bytes = image.toBytes();
            if (bytes.length == 0 || bytes.length > MAX_IMAGE_BYTES) {
                throw new IllegalStateException("Invalid profile image size.");
            }
            return bytes;
        });
    }

    public Task<Void> saveImage(String userId, byte[] bytes) {
        if (bytes == null || bytes.length == 0 || bytes.length > MAX_IMAGE_BYTES) {
            throw new IllegalArgumentException("Invalid profile image size.");
        }

        return imageRef(userId).set(
                Collections.singletonMap("image", Blob.fromBytes(bytes))
        );
    }

    public Task<Void> removeImage(String userId) {
        return imageRef(userId).delete();
    }
}
