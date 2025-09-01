package com.example.mvvmpractice;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.mvvmpractice.User;
import com.example.mvvmpractice.UserRepository;

import java.util.List;

public class UserViewModel extends ViewModel {
    private MutableLiveData<List<User>> users;
    private UserRepository userRepository;

    public UserViewModel() {
        userRepository = UserRepository.getInstance();
    }

    public LiveData<List<User>> getUsers() {
        if (users == null) {
            users = userRepository.getUsers();
        }
        return users;
    }
}
