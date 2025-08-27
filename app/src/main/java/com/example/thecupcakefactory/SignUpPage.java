package com.example.thecupcakefactory;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

public class SignUpPage extends AppCompatActivity {

    DB_Operations db_operations;
    EditText txtEmail, txtFname, txtLname, txtPass, txtRetypepass;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up_page);

        db_operations = new DB_Operations(this);
        txtEmail = findViewById(R.id.txtSignUpEmail);
        txtFname = findViewById(R.id.txtSignUpFN);
        txtLname = findViewById(R.id.txtSignUpLN);
        txtPass = findViewById(R.id.txtSignUpPassword);
        txtRetypepass = findViewById(R.id.txtSignUpRetypePass);

    }

    public void createUser(View view){
        User user = new User();

        boolean checked = true;

        if(checkEmpty(txtEmail) || checkEmpty(txtFname) || checkEmpty(txtLname) || checkEmpty(txtPass) || checkEmpty(txtRetypepass)){
            checked = false;
            Toast.makeText(this, "Empty Fields Please Check Again!", Toast.LENGTH_SHORT).show();
        }

        if(!checkPassword(txtPass)){
            checked = false;
            Toast.makeText(this, "Password not matched!", Toast.LENGTH_SHORT).show();
        }

        if(checked){
            try{

                user.setuEmail(txtEmail.getText().toString());
                user.setuFirstName(txtFname.getText().toString());
                user.setuLastName(txtLname.getText().toString());
                user.setuPassword(txtPass.getText().toString());
                user.setuType("Member");

                if(db_operations.insertUser(user)>0){
                    Toast.makeText(this, "User Inserted!", Toast.LENGTH_SHORT).show();
                }else{
                    Toast.makeText(this, "User Not Inserted!", Toast.LENGTH_SHORT).show();
                }

            }catch (Exception ex){
                Toast.makeText(this, "User Not Inserted!", Toast.LENGTH_SHORT).show();
            }
        }




    }

    public boolean checkEmpty(EditText editText){
        return editText.getText().toString().isEmpty();
    }
    
    public boolean checkPassword(EditText editText){
        if(txtPass.getText().toString().equals(txtRetypepass.getText().toString())){
            return true;
        }
        return false;
    }
}