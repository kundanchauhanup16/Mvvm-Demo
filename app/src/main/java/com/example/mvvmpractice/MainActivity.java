package com.example.mvvmpractice;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private UserViewModel userViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // make sure you have this layout

        userViewModel = new ViewModelProvider(this).get(UserViewModel.class);

        userViewModel.getUsers().observe(this, new Observer<List<User>>() {
            @Override
            public void onChanged(List<User> users) {
                if (users != null && !users.isEmpty()) {
                    for (User user : users) {
                        Log.d("API_RESPONSE", "ID: " + user.getId()
                                + ", Name: " + user.getName()
                                + ", Email: " + user.getEmail());
                    }
                } else {
                    Log.d("API_RESPONSE", "No users fetched");
                }
            }
        });
    }
}
