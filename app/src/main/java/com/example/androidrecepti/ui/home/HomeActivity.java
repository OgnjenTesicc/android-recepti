package com.example.androidrecepti.ui.home;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.example.androidrecepti.MainActivity;
import com.example.androidrecepti.R;
import com.example.androidrecepti.data.remote.auth.AuthService;
import com.example.androidrecepti.data.remote.auth.FirebaseAuthCallback;
import com.example.androidrecepti.data.sync.CatalogSyncService;
import com.example.androidrecepti.data.sync.SyncCallback;
import com.example.androidrecepti.ui.lists.ListsFragment;
import com.example.androidrecepti.ui.map.MapFragment;
import com.example.androidrecepti.ui.profile.ProfileFragment;
import com.example.androidrecepti.ui.search.SearchFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomeActivity extends AppCompatActivity {

    private static final String SELECTED_DESTINATION =
            "selected_destination";

    private AuthService authService;
    private BottomNavigationView bottomNavigation;
    private OnBackPressedCallback backCallback;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        authService = new AuthService(this);

        if (!authService.isUserLoggedIn()) {
            openLoginScreen();
            return;
        }

        WindowCompat.enableEdgeToEdge(getWindow());

        setContentView(R.layout.activity_home);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.homeRoot),
                (view, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );

                    view.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return WindowInsetsCompat.CONSUMED;
                }
        );

        bottomNavigation = findViewById(R.id.bottomNavigation);

        setupNavigation(savedInstanceState);

        if (savedInstanceState == null) {
            synchronizePublicProfile();
            synchronizeCatalogs();
        }
    }

    private void setupNavigation(Bundle savedInstanceState) {

        int selectedDestination = R.id.nav_home;

        if (savedInstanceState != null) {
            selectedDestination = savedInstanceState.getInt(
                    SELECTED_DESTINATION,
                    R.id.nav_home
            );
        }

        bottomNavigation.setSelectedItemId(selectedDestination);

        backCallback = new OnBackPressedCallback(
                selectedDestination != R.id.nav_home
        ) {
            @Override
            public void handleOnBackPressed() {
                bottomNavigation.setSelectedItemId(R.id.nav_home);
            }
        };

        getOnBackPressedDispatcher().addCallback(
                this,
                backCallback
        );

        bottomNavigation.setOnItemSelectedListener(item -> {

            int itemId = item.getItemId();

            if (showDestination(itemId)) {

                backCallback.setEnabled(
                        itemId != R.id.nav_home
                );

                return true;
            }

            return false;
        });

        if (getSupportFragmentManager()
                .findFragmentById(R.id.fragmentContainer) == null) {

            showDestination(selectedDestination);
        }
    }

    private boolean showDestination(int itemId) {

        Fragment fragment;

        if (itemId == R.id.nav_home) {
            fragment = new HomeFragment();

        } else if (itemId == R.id.nav_search) {
            fragment = new SearchFragment();

        } else if (itemId == R.id.nav_map) {
            fragment = new MapFragment();

        } else if (itemId == R.id.nav_lists) {
            fragment = new ListsFragment();

        } else if (itemId == R.id.nav_profile) {
            fragment = new ProfileFragment();

        } else {
            return false;
        }

        Fragment currentFragment =
                getSupportFragmentManager()
                        .findFragmentById(R.id.fragmentContainer);

        if (currentFragment != null
                && currentFragment.getClass() == fragment.getClass()) {
            return true;
        }

        getSupportFragmentManager()
                .beginTransaction()
                .setReorderingAllowed(true)
                .replace(R.id.fragmentContainer, fragment)
                .commit();

        return true;
    }

    private void synchronizePublicProfile() {

        authService.ensureCurrentPublicProfile(
                new FirebaseAuthCallback() {

                    @Override
                    public void onSuccess() {
                        Log.d(
                                "HomeActivity",
                                "Public profile is available."
                        );
                    }

                    @Override
                    public void onFailure(Exception exception) {
                        Log.w(
                                "HomeActivity",
                                "Public profile synchronization failed.",
                                exception
                        );
                    }
                }
        );
    }

    private void synchronizeCatalogs() {

        CatalogSyncService catalogSyncService =
                new CatalogSyncService(this);

        catalogSyncService.syncAllCatalogs(new SyncCallback() {

            @Override
            public void onSuccess() {
                Log.d(
                        "CatalogSync",
                        "All catalogs synchronized."
                );
            }

            @Override
            public void onFailure(Exception exception) {
                Log.e(
                        "CatalogSync",
                        "Synchronization failed.",
                        exception
                );
            }
        });
    }

    private void openLoginScreen() {

        Intent intent = new Intent(
                HomeActivity.this,
                MainActivity.class
        );

        intent.setFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK
                        | Intent.FLAG_ACTIVITY_CLEAR_TASK
        );

        startActivity(intent);
        finish();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {

        if (bottomNavigation != null) {
            outState.putInt(
                    SELECTED_DESTINATION,
                    bottomNavigation.getSelectedItemId()
            );
        }

        super.onSaveInstanceState(outState);
    }
}