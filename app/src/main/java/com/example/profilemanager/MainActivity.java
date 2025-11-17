package com.example.profilemanager;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity  extends AppCompatActivity {
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button openInGMM = findViewById(R.id.openMapsButton);
        openInGMM.setOnClickListener(this::OnOpenInGoogleMaps);
    }

    public void OnOpenInGoogleMaps(View view) {
        EditText address = (EditText) findViewById(R.id.postalCodeField);

        Uri gmmIntentUri = Uri.parse("http://maps.google.co.in/maps?q=" + address.getText());
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);

        mapIntent.setPackage("com.google.android.apps.maps");

        startActivity(mapIntent);
    }

    ActivityResultLauncher<Intent> profileActivityResultLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    if (result.getResultCode() == Activity.RESULT_OK) {
                        Intent data = result.getData();
                        ImageView avatarImage = (ImageView) findViewById(R.id.imageView);

                        int imageId = data.getIntExtra("imageID", R.id.flag00);
                        String drawableName = "flag_emp";

                        // found if-else as the best way to remove the switch statement errors
                        if (imageId == R.id.flag00) {
                            drawableName = "flag_00";
                        } else if (imageId == R.id.flag01) {
                            drawableName = "flag_01";
                        } else if (imageId == R.id.flag02) {
                            drawableName = "flag_02";
                        } else if (imageId == R.id.flag03) {
                            drawableName = "flag_03";
                        } else if (imageId == R.id.flag04) {
                            drawableName = "flag_04";
                        } else if (imageId == R.id.flag05) {
                            drawableName = "flag_05";
                        } else if (imageId == R.id.flag06) {
                            drawableName = "flag_06";
                        } else if (imageId == R.id.flag07) {
                            drawableName = "flag_07";
                        } else {
                            drawableName = "flag_08";
                        }

                        int resID = getResources().getIdentifier(drawableName, "drawable", getPackageName());
                        avatarImage.setImageResource(resID);
                    }
                }
            });

    public void OnSetAvatarButton(View view) {
        Intent intent = new Intent(getApplicationContext(), ProfileActivity.class);
        profileActivityResultLauncher.launch(intent);
    }
}
