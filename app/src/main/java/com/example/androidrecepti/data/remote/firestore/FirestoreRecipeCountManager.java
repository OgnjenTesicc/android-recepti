package com.example.androidrecepti.data.remote.firestore;

import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.AggregateSource;
import com.google.firebase.firestore.FirebaseFirestore;

/** Counts published recipes for user profiles. */
public class FirestoreRecipeCountManager {

    private final FirebaseFirestore firestore = FirebaseFirestore.getInstance();

    /**
     * The current shared data contract stores published recipes in recipes.
     * Only server-acknowledged documents are counted; local drafts and
     * unsynchronized changes are not included.
     */
    public Task<Long> countPublishedByAuthor(String authorId) {
        if (authorId == null || authorId.trim().isEmpty()) {
            throw new IllegalArgumentException("Author ID is required.");
        }

        return firestore.collection(FirestoreCollections.RECIPES)
                .whereEqualTo("authorId", authorId)
                .count()
                .get(AggregateSource.SERVER)
                .continueWith(task -> task.getResult().getCount());
    }
}
