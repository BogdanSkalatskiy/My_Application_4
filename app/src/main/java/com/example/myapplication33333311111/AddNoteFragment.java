package com.example.myapplication33333311111;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

public class AddNoteFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_add_note, container, false);

        Button btnSave = view.findViewById(R.id.btnSave);
        EditText etTitle = view.findViewById(R.id.et_title);
        EditText etText = view.findViewById(R.id.et_text);

        if (btnSave != null) {
            btnSave.setOnClickListener(v -> {
                Bundle bundle = new Bundle();
                bundle.putString("noteTitle", etTitle.getText().toString());
                bundle.putString("noteText", etText.getText().toString());

                Navigation.findNavController(v).navigate(R.id.action_addNoteFragment_to_noteDetailFragment, bundle);
            });
        }

        return view;
    }
}