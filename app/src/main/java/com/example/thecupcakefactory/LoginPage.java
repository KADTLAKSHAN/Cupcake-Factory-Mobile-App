package com.example.thecupcakefactory;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

public class LoginPage extends AppCompatActivity {

    DB_Operations db_operations;
    Spinner spinner;
    EditText txtEmail, txtPassword;
    Button btnLogin;

    int numOfAttempts =3;

    String utp = "";

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_page);

        spinner = findViewById(R.id.spinnerLogin);
        txtEmail = findViewById(R.id.txtLoginEmail);
        txtPassword = findViewById(R.id.txtLoginPassword);
        btnLogin = findViewById(R.id.btnLogin);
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

        txtEmail.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if(!txtEmail.getText().toString().isEmpty() && !txtPassword.getText().toString().isEmpty()){
                    btnLogin.setEnabled(true);
                }else{
                    btnLogin.setEnabled(false);
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        txtPassword.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if(!txtEmail.getText().toString().isEmpty()){
                    btnLogin.setEnabled(true);
                }else{
                    btnLogin.setEnabled(false);
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });



    }

    public void clickSignUp(View view){
        Intent intent = new Intent(this,SignUpPage.class);
        startActivity(intent);
    }

    public void loginClick(View view){

        String userEmail = txtEmail.getText().toString();
        String password = txtPassword.getText().toString();

        ProgressDialog progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Authenticating...");
        progressDialog.setTitle("Login");
        progressDialog.show();

        Intent intentm = new Intent(this,MemberProducts.class);
        Intent intenta = new Intent(this,AdminMenu.class);


        new android.os.Handler().postDelayed(new Runnable() {
            @Override
            public void run() {


                if(db_operations.userLogin(userEmail,password,utp)){

                    if(utp.equals("Member")){
                        intentm.putExtra("Useremail",userEmail);
                        startActivity(intentm);
                    }else{
                        intenta.putExtra("Useremail",userEmail);
                        startActivity(intenta);
                    }



                }else if(userEmail.equals("Admin") && password.equals("123") && utp.equals("Admin")){
                    intenta.putExtra("Useremail",userEmail);
                    startActivity(intenta);
                }else{

                    --numOfAttempts;

                    if(numOfAttempts == 0){
                        btnLogin.setEnabled(false);
                    }

                    Toast.makeText(LoginPage.this, "Loging Failed!", Toast.LENGTH_SHORT).show();
                }

                progressDialog.dismiss();

            }
        },1000);
    }


}