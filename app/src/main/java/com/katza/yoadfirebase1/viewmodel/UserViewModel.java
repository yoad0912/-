package com.katza.yoadfirebase1.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.katza.yoadfirebase1.model.UserProfile;
import com.katza.yoadfirebase1.repository.UserRepository;

public class UserViewModel extends ViewModel {
    private final UserRepository repository = new UserRepository();
    private final MutableLiveData<UserProfile> userProfile = new MutableLiveData<>();
    private final MutableLiveData<Boolean> saveStatus = new MutableLiveData<>();

    public LiveData<UserProfile> getUserProfile() { return userProfile; }
    public LiveData<Boolean> getSaveStatus() { return saveStatus; }

    public void saveProfile(UserProfile profile) {
        repository.saveUserProfile(profile, saveStatus);
    }

    public void fetchProfile(String uid) {
        repository.loadUserProfile(uid, userProfile);
    }
}