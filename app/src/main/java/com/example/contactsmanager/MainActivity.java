package com.example.contactsmanager;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.contactsmanager.adapters.ContactAdapter;
import com.example.contactsmanager.databinding.ActivityMainBinding;
import com.example.contactsmanager.handlers.MainActivityClickHandlers;
import com.example.contactsmanager.infra.ContactDatabase;
import com.example.contactsmanager.models.Contact;
import com.example.contactsmanager.viewmodels.ContactViewModel;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    ActivityMainBinding binding;
    ContactDatabase db;
    List<Contact> contacts = new ArrayList<>();
    MainActivityClickHandlers handlers;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main);
        handlers = new MainActivityClickHandlers(this);
        binding.setClickHandler(handlers);
        RecyclerView recyclerView = binding.recycler;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);
        ContactAdapter adapter = new ContactAdapter(contacts);
        db = ContactDatabase.getInstance(this);
        ContactViewModel viewModel = new ViewModelProvider(this).get(ContactViewModel.class);
        Contact newContact = new Contact( "testevaldo", "teste@teste.com");
        viewModel.add(newContact);
        viewModel.getAll().observe(this,
                new Observer<List<Contact>>() {
                    @Override
                    public void onChanged(List<Contact> contactsDb) {
                        contacts.clear();
                        for(Contact c: contactsDb){
                            Log.d("CONTATO", c.getName());
                            contacts.add(c);
                        }
                        adapter.notifyDataSetChanged();
                    }
                }
        );
        recyclerView.setAdapter(adapter);
    }
}