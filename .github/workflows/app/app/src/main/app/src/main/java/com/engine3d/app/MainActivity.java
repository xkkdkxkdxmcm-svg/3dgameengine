
package com.engine3d.app;

import android.Manifest;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.security.SecureRandom;

public class MainActivity extends AppCompatActivity {

    private EditText codeInput;
    private TextView status;
    private String myCode = "";

    private final SecureRandom random = new SecureRandom();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        createInterface();

        if (ContextCompat.checkSelfPermission(
                this, Manifest.permission.RECORD_AUDIO)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.RECORD_AUDIO},
                    100
            );
        }
    }

    private void createInterface() {

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(28, 35, 28, 35);
        root.setBackgroundColor(Color.rgb(12, 16, 27));

        TextView title = new TextView(this);
        title.setText("3D GAME ENGINE");
        title.setTextColor(Color.WHITE);
        title.setTextSize(27);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("INTERNET VOICE CONNECTION");
        subtitle.setTextColor(Color.rgb(0, 210, 255));
        subtitle.setTextSize(12);
        subtitle.setGravity(Gravity.CENTER);

        TextView info = new TextView(this);
        info.setText(
                "\nArkadaşınla bağlantı kurmak için\n" +
                "oda kodunu oluştur veya arkadaşının\n" +
                "kodunu gir."
        );
        info.setTextColor(Color.LTGRAY);
        info.setTextSize(15);
        info.setGravity(Gravity.CENTER);

        Button createButton = new Button(this);
        createButton.setText("BAĞLANTI KODU OLUŞTUR");

        codeInput = new EditText(this);
        codeInput.setSingleLine(true);
        codeInput.setHint("Arkadaşının bağlantı kodu");
        codeInput.setHintTextColor(Color.GRAY);
        codeInput.setTextColor(Color.WHITE);
        codeInput.setTextSize(17);
        codeInput.setGravity(Gravity.CENTER);
        codeInput.setBackgroundColor(Color.rgb(35, 43, 60));
        codeInput.setPadding(15, 15, 15, 15);

        Button copyButton = new Button(this);
        copyButton.setText("KODUMU KOPYALA");

        Button joinButton = new Button(this);
        joinButton.setText("ARA");

        status = new TextView(this);
        status.setText("Bağlantı bekleniyor...");
        status.setTextColor(Color.rgb(0, 220, 150));
        status.setTextSize(15);
        status.setGravity(Gravity.CENTER);

        root.addView(title);
        root.addView(subtitle);
        root.addView(info);

        addSpace(root, 25);
        root.addView(createButton);
        addSpace(root, 12);
        root.addView(codeInput);
        addSpace(root, 12);
        root.addView(copyButton);
        addSpace(root, 12);
        root.addView(joinButton);
        addSpace(root, 25);
        root.addView(status);

        setContentView(root);

        createButton.setOnClickListener(v -> createCode());

        copyButton.setOnClickListener(v -> copyCode());

        joinButton.setOnClickListener(v -> connect());
    }

    private void addSpace(LinearLayout layout, int height) {
        View space = new View(this);
        layout.addView(space,
                new LinearLayout.LayoutParams(1, height));
    }

    private void createCode() {

        String characters = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";

        StringBuilder builder = new StringBuilder();

        for (int i = 0; i < 6; i++) {
            builder.append(
                    characters.charAt(
                            random.nextInt(characters.length())
                    )
            );
        }

        myCode = builder.toString();

        codeInput.setText(myCode);

        status.setText("Oda kodun oluşturuldu: " + myCode);
    }

    private void copyCode() {

        if (myCode.isEmpty()) {
            Toast.makeText(this,
                    "Önce bağlantı kodu oluştur!",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        ClipboardManager clipboard =
                (ClipboardManager) getSystemService(
                        Context.CLIPBOARD_SERVICE);

        clipboard.setPrimaryClip(
                ClipData.newPlainText("Connection Code", myCode)
        );

        Toast.makeText(this,
                "Kod kopyalandı!",
                Toast.LENGTH_SHORT).show();
    }

    private void connect() {

        String code = codeInput.getText()
                .toString()
                .trim()
                .toUpperCase();

        if (code.length() != 6) {
            codeInput.setError("6 karakterli kod gir!");
            return;
        }

        if (ContextCompat.checkSelfPermission(
                this, Manifest.permission.RECORD_AUDIO)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.RECORD_AUDIO},
                    100
            );

            status.setText("Mikrofon izni bekleniyor.");
            return;
        }

        status.setText(
                "Kod alındı: " + code +
                "\nSunucu bağlantısı sonraki aşamada kurulacak."
        );
    }
                             }
