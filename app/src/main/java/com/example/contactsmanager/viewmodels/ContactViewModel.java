package com.example.contactsmanager.viewmodels;

import android.app.Application;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.contactsmanager.models.Contact;
import com.example.contactsmanager.repositories.ContactRepository;

import java.util.List;

public class ContactViewModel extends AndroidViewModel {
    private ContactRepository repository;

    private LiveData<List<Contact>> allContacts;
    public ContactViewModel(@NonNull Application application) {
        super(application);
        this.repository = new ContactRepository(application);
    }

    public LiveData<List<Contact>> getAll(){
        this.allContacts = repository.getAll();
        return this.allContacts;
    }

    public void add(Contact contact){
        repository.add(contact);
    }

    public void delete(Contact contact){
        repository.delete(contact);
    }
}
