package com.example.project4;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText etMaps = findViewById(R.id.et_maps);
        EditText etBrowser = findViewById(R.id.et_browser);
        EditText etContacts = findViewById(R.id.et_contacts);

        ImageButton btnOpenMaps = findViewById(R.id.btn_open_maps);
        ImageButton btnOpenBrowser = findViewById(R.id.btn_open_browser);
        ImageButton btnOpenContacts = findViewById(R.id.btn_open_contacts);

        btnOpenMaps.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String location = etMaps.getText().toString();
                Uri gmmIntentUri = Uri.parse("geo:0,0?q=" + Uri.encode(location));
                Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
                mapIntent.setPackage("com.google.android.apps.maps");

                if (mapIntent.resolveActivity(getPackageManager()) != null) {
                    startActivity(mapIntent);
                }
            }
        });

        btnOpenBrowser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String url = etBrowser.getText().toString();
                if (!url.startsWith("http://") && !url.startsWith("https://")) {
                    url = "https://" + url;
                }
                Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));

                if (browserIntent.resolveActivity(getPackageManager()) != null) {
                    startActivity(browserIntent);
                }
            }
        });

        btnOpenContacts.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String contactName = etContacts.getText().toString();
                Intent contactsIntent;

                if (contactName.isEmpty()) {
                    contactsIntent = new Intent(Intent.ACTION_VIEW, ContactsContract.Contacts.CONTENT_URI);
                } else {
                    Uri uri = Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_FILTER_URI, Uri.encode(contactName));
                    contactsIntent = new Intent(Intent.ACTION_VIEW, uri);
                }

                if (contactsIntent.resolveActivity(getPackageManager()) != null) {
                    startActivity(contactsIntent);
                }
            }
        });
    }
}
