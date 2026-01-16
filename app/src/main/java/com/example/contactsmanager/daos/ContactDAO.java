package com.example.contactsmanager.daos;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.contactsmanager.models.Contact;

import java.util.List;

@Dao
public interface ContactDAO {
    @Insert
    void add(Contact contact);

    @Delete
    void delete(Contact contact);

    @Query("SELECT * FROM contacts")
    LiveData<List<Contact>> getAll();
}
