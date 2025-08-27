package com.example.thecupcakefactory;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class AdminMenu extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_menu);
    }

    @Override
    public void onBackPressed() {

    }

    public void logout(View view){
        Intent intent = new Intent(this,LoginPage.class);
        startActivity(intent);
    }

    public void manageUserAccount(View view){
        Intent intent = new Intent(this,ManageUserAccounts.class);
        startActivity(intent);
    }

    public void manageCategory(View view){
        Intent intent = new Intent(this,ManageCategory.class);
        startActivity(intent);
    }

    public void manageProduct(View view){
        Intent intent = new Intent(this,ManageProduct.class);
        startActivity(intent);
    }

    public void manageOrder(View view){
        Intent intent = new Intent(this,ManageOrders.class);
        startActivity(intent);
    }
}