package com.example.thecupcakefactory;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import java.util.ArrayList;

public class ViewAllUsers extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_all_users);

        DB_Operations db = new DB_Operations(this);

        ArrayList<User> userArrayList = db.viewAllUsers();
        ArrayList<String> userList = new ArrayList<>();

        if(userArrayList != null){
            int count = userArrayList.size();
            String user="";

            for(int i=0; i<count; i++){
                User u = userArrayList.get(i);
                user = "*User Email = "+u.getuEmail() + "\n" + "*User Firstname = "+u.getuFirstName() + "\n" +"*User Lastname = "+u.getuLastName() + "\n" +"*User Password = "+u.getuPassword() + "\n" +"*User Type = "+ u.getuType();
                userList.add(user);
            }

            ListView listView;
            listView = findViewById(R.id.lstViewAllUsers2);

            ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,userList);
            listView.setAdapter(adapter);
        }
    }
}