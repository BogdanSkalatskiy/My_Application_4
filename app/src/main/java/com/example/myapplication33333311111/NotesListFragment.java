package com.example.myapplication33333311111;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class NotesListFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_notes_list, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.rv_notes);
        View btnAdd = view.findViewById(R.id.btnAdd);

        List<Note> notes = new ArrayList<>();
        notes.add(new Note("Перша нотатка", "Баджера дуже крутий кацап."));
        notes.add(new Note("Плани на завтра", "Пограти тунчики."));
        notes.add(new Note("Продукти", "Купити пиво, сухаріки а дальше буде видно."));

        NotesAdapter adapter = new NotesAdapter(notes);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);

        btnAdd.setOnClickListener(v ->
                Navigation.findNavController(v).navigate(R.id.action_notesListFragment_to_addNoteFragment)
        );

        return view;
    }
}