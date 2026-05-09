package com.example.sistemkelolasiswa;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

public class LoginActivity extends Activity {
    private EditText email, pass;
    private Button login;
    private ImageView imgShowPassword;
    private boolean isPasswordVisible = false;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        try {
            setContentView(R.layout.activity_login);

            // Inisialisasi View
            email = findViewById(R.id.edtEmail);
            pass = findViewById(R.id.edtPassword);
            login = findViewById(R.id.btnLogin);
            imgShowPassword = findViewById(R.id.imgShowPassword);

            // Fitur Show/Hide Password
            if (imgShowPassword != null) {
                imgShowPassword.setOnClickListener(v -> {
                    isPasswordVisible = !isPasswordVisible;
                    if (isPasswordVisible) {
                        pass.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                        imgShowPassword.setAlpha(1.0f);
                    } else {
                        pass.setTransformationMethod(PasswordTransformationMethod.getInstance());
                        imgShowPassword.setAlpha(0.5f);
                    }
                    pass.setSelection(pass.getText().length());
                });
            }

            // Logika Login
            if (login != null) {
                login.setOnClickListener(v -> {
                    String e = email.getText().toString().trim();
                    String p = pass.getText().toString();

                    if (e.isEmpty() || p.isEmpty()) {
                        Toast.makeText(this, "Email dan password wajib diisi", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    // Kredensial: admin@sekolah.com | Skh078Ti
                    if (e.equals("admin@sekolah.com") && p.equals("Skh078Ti")) {
                        try {
                            Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                            startActivity(intent);
                            finish(); 
                        } catch (Exception err) {
                            Toast.makeText(this, "Gagal membuka halaman utama: " + err.getMessage(), Toast.LENGTH_LONG).show();
                        }
                    } else {
                        Toast.makeText(this, "Login gagal. Periksa kembali email dan password.", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        } catch (Exception e) {
            Toast.makeText(this, "Gagal memuat halaman: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
