package com.katza.yoadfirebase1.repository;

import androidx.lifecycle.MutableLiveData;
import com.google.firebase.firestore.FirebaseFirestore;
import com.katza.yoadfirebase1.model.UserProfile;

public class UserRepository {
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();

    public void saveUserProfile(UserProfile profile, MutableLiveData<Boolean> isSaved) {
        db.collection("users").document(profile.getUid())
                .set(profile)
                .addOnSuccessListener(unused -> isSaved.setValue(true))
                .addOnFailureListener(e -> isSaved.setValue(false));
    }

    public void loadUserProfile(String uid, MutableLiveData<UserProfile> profileLiveData) {
        db.collection("users").document(uid)
                .get()
                .addOnSuccessListener(snapshot -> {
                    if (snapshot.exists()) {
                        profileLiveData.setValue(snapshot.toObject(UserProfile.class));
                    }
                });
    }
}