package com.example.thecupcakefactory;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

public class ManageUserAccounts extends AppCompatActivity {

    EditText txtFirstName, txtLastName, txtEmail, txtPassword;
    Spinner spinner;
    DB_Operations db_operations;

    String utp;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_user_accounts);

        txtEmail = findViewById(R.id.txtManageuserEmail);
        txtFirstName = findViewById(R.id.txtManOrderID);
        txtLastName = findViewById(R.id.txtCategoryName);
        txtPassword = findViewById(R.id.txtManageuserPassword);
        spinner = findViewById(R.id.spinnerManOrderStatus);
        db_operations = new DB_Operations(this);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,R.array.userType, android.R.layout.simple_spinner_item);
        spinner.setAdapter(adapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                utp = adapterView.getItemAtPosition(i).toString();
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });


    }

    public void viewAllUsers(View view){
        Intent intent = new Intent(this,ViewAllUsers.class);
        startActivity(intent);
    }

    public void findUser(View view){
        try {
            User user = db_operations.findUser(txtEmail.getText().toString());
            if(user != null){
                txtFirstName.setText(user.getuFirstName());
                txtLastName.setText(user.getuLastName());
                txtPassword.setText(user.getuPassword());

                ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,R.array.userType, android.R.layout.simple_spinner_item);
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                spinner.setAdapter(adapter);
                String ut = user.getuType().toString();

                if(ut != null){
                    int sprinnerPosition = adapter.getPosition(ut);
                    spinner.setSelection(sprinnerPosition);
                }
            }else{
                Toast.makeText(this, "User Record Not Found!", Toast.LENGTH_SHORT).show();
            }

        }catch (Exception ex){
            Log.e("Find","Error" + ex.getMessage());
        }
    }
    
    public void updateUser(View view){
        
        try{
            
            User user = new User();
            user.setuEmail(txtEmail.getText().toString());
            user.setuFirstName(txtFirstName.getText().toString());
            user.setuLastName(txtLastName.getText().toString());
            user.setuPassword(txtPassword.getText().toString());
            user.setuType(utp);
            
            if(db_operations.updateUser(user)>0){
                Toast.makeText(this, "User record updated!", Toast.LENGTH_SHORT).show();
            }
            
        }catch (Exception ex){
            Log.e("Find","Error " + ex.getMessage());
        }
        
    }

    public void deleteUser(View view){

        try{

            if(db_operations.deleteUser(txtEmail.getText().toString())>0){
                Toast.makeText(this, "User record deleted!", Toast.LENGTH_SHORT).show();
            }

        }catch (Exception ex){
            Log.e("Find","Error " + ex.getMessage());
        }

    }

    public void insertUser(View view){
        User user = new User();

        if(!checkEmpty(txtEmail) && !checkEmpty(txtFirstName) && !checkEmpty(txtLastName) && !checkEmpty(txtPassword)){
            try{

                user.setuEmail(txtEmail.getText().toString());
                user.setuFirstName(txtFirstName.getText().toString());
                user.setuLastName(txtLastName.getText().toString());
                user.setuPassword(txtPassword.getText().toString());
                user.setuType(utp);

                if(db_operations.insertUser(user)>0){
                    Toast.makeText(this, "User Inserted!", Toast.LENGTH_SHORT).show();
                }else{
                    Toast.makeText(this, "User Not Inserted!", Toast.LENGTH_SHORT).show();
                }

            }catch (Exception ex){
                Toast.makeText(this, "User Not Inserted!", Toast.LENGTH_SHORT).show();
            }
        }else{
            Toast.makeText(this, "Empty Fields Please Check Again!", Toast.LENGTH_SHORT).show();
        }

    }

    public boolean checkEmpty(EditText editText){
        return editText.getText().toString().isEmpty();
    }

    public void clearAll(View view){
        txtEmail.setText(null);
        txtFirstName.setText(null);
        txtLastName.setText(null);
        txtPassword.setText(null);
        spinner.setAdapter(null);
    }





}