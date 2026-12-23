package com.example.androidrecepti.ui.profile;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.androidrecepti.R;
import com.example.androidrecepti.data.remote.firestore.FirestoreUserManager;
import com.example.androidrecepti.data.remote.firestore.FirestoreUserManager.PublicProfilePage;
import com.example.androidrecepti.domain.model.PublicProfile;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Entry point for visiting another user's public profile. */
public class UserProfilesActivity extends AppCompatActivity {

    private final FirestoreUserManager userManager = new FirestoreUserManager();
    private final List<PublicProfile> profiles = new ArrayList<>();
    private final Set<String> displayedIds = new HashSet<>();
    private ArrayAdapter<String> adapter;
    private PublicProfilePage lastPage;
    private String viewerId;
    private TextView status;
    private ProgressBar progress;
    private Button loadMoreButton;
    private boolean loading;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_profiles);

        View root = findViewById(R.id.userProfilesRoot);
        int left = root.getPaddingLeft();
        int top = root.getPaddingTop();
        int right = root.getPaddingRight();
        int bottom = root.getPaddingBottom();
        ViewCompat.setOnApplyWindowInsetsListener(root, (view, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.displayCutout());
            view.setPadding(left + bars.left, top + bars.top,
                    right + bars.right, bottom + bars.bottom);
            return insets;
        });
        ViewCompat.requestApplyInsets(root);

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user == null || !user.isEmailVerified()) {
            finish();
            return;
        }
        viewerId = user.getUid();

        status = findViewById(R.id.userProfilesStatus);
        progress = findViewById(R.id.userProfilesProgress);
        loadMoreButton = findViewById(R.id.loadMoreProfilesButton);
        ListView list = findViewById(R.id.userProfilesList);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,
                new ArrayList<String>());
        list.setAdapter(adapter);
        list.setOnItemClickListener((parent, view, position, id) -> {
            if (hasActiveSession() && position < profiles.size()) {
                startActivity(PublicProfileActivity.newIntent(this, profiles.get(position).getId()));
            }
        });

        findViewById(R.id.userProfilesBackButton).setOnClickListener(v -> finish());
        loadMoreButton.setOnClickListener(v -> loadNextPage());
        loadNextPage();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (viewerId != null && !hasActiveSession()) {
            finish();
        }
    }

    private boolean hasActiveSession() {
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        return user != null && user.isEmailVerified() && user.getUid().equals(viewerId);
    }

    private boolean canUpdateUi() {
        return !isFinishing() && !isDestroyed() && hasActiveSession();
    }

    private void loadNextPage() {
        if (loading || !hasActiveSession()
                || (lastPage != null && !lastPage.hasMore())) {
            return;
        }

        loading = true;
        progress.setVisibility(View.VISIBLE);
        loadMoreButton.setEnabled(false);
        status.setVisibility(View.GONE);

        userManager.getPublicProfilesPage(lastPage)
                .addOnSuccessListener(page -> {
                    if (!canUpdateUi()) {
                        return;
                    }

                    lastPage = page;
                    for (PublicProfile profile : page.getProfiles()) {
                        if (!viewerId.equals(profile.getId()) && displayedIds.add(profile.getId())) {
                            profiles.add(profile);
                            adapter.add(profile.getUsername());
                        }
                    }

                    finishLoading();
                    loadMoreButton.setText(R.string.public_profiles_load_more);
                    loadMoreButton.setVisibility(page.hasMore() ? View.VISIBLE : View.GONE);

                    if (profiles.isEmpty() && !page.hasMore()) {
                        status.setText(R.string.public_profiles_empty);
                        status.setVisibility(View.VISIBLE);
                    }
                })
                .addOnFailureListener(exception -> {
                    if (!canUpdateUi()) {
                        return;
                    }

                    finishLoading();
                    status.setText(R.string.public_profiles_load_failed);
                    status.setVisibility(View.VISIBLE);
                    loadMoreButton.setText(R.string.public_profiles_retry);
                    loadMoreButton.setVisibility(View.VISIBLE);
                });
    }

    private void finishLoading() {
        loading = false;
        progress.setVisibility(View.GONE);
        loadMoreButton.setEnabled(true);
    }
}
