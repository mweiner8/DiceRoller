package com.example.finalapp.activities;

import static androidx.preference.PreferenceManager.getDefaultSharedPreferences;

import android.content.SharedPreferences;
import android.os.Bundle;

import com.example.finalapp.R;
import com.example.finalapp.lib.Utils;
import com.example.finalapp.model.DiceRoll;
import com.google.android.material.snackbar.Snackbar;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.view.View;

import com.example.finalapp.databinding.ActivityMainBinding;

import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private DiceRoll mDiceRoll;
    private ArrayList<Integer> mNumberHistory;
    private final String numberHistoryKey = "NUMBER_HISTORY";
    private final String diceCountKey = "DICE_COUNT";
    private Snackbar mSnackBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.dice_options, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.contentMain.spinnerDiceCount.setAdapter(adapter);

        setSupportActionBar(binding.toolbar);

        binding.fab.setOnClickListener(this::handleFABClick);

        mDiceRoll = new DiceRoll();

        if (savedInstanceState != null) {
            int savedDiceCount = savedInstanceState.getInt(diceCountKey, 1);
            mDiceRoll.setNumberOfDice(savedDiceCount);
        }

        initializeHistoryList(savedInstanceState);

        mSnackBar = Snackbar.make(findViewById(android.R.id.content), "", Snackbar.LENGTH_LONG).setAction("Action", null);
    }

    private void handleFABClick(View view){
        int numDice = Integer.parseInt(binding.contentMain.spinnerDiceCount.getSelectedItem().toString());
        mDiceRoll.setNumberOfDice(numDice);
        int result = mDiceRoll.rollDice();
        mNumberHistory.add(result);
        binding.contentMain.tvDiceResult.setText(String.valueOf(result));
    }

    private void initializeHistoryList(Bundle savedInstanceState) {
        if (savedInstanceState != null) {
            mNumberHistory = savedInstanceState.getIntegerArrayList(numberHistoryKey);
        } else {
            String history = getDefaultSharedPreferences(this).getString("NUMBER_HISTORY", null);
            mNumberHistory = Utils.getNumberListFromJSONString(history);
        }

        if (mNumberHistory == null) {
            mNumberHistory = new ArrayList<>();
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putIntegerArrayList(numberHistoryKey, mNumberHistory);
        int numDice = Integer.parseInt(binding.contentMain.spinnerDiceCount.getSelectedItem().toString());
        outState.putInt(diceCountKey, numDice);
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        int currentDice = mDiceRoll.getNumberOfDice();
        binding.contentMain.spinnerDiceCount.setSelection(currentDice - 1);
    }

    @Override
    protected void onStop() {
        super.onStop();

        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(this);
        SharedPreferences.Editor editor = defaultSharedPreferences.edit();

        String historyString = Utils.getJSONStringFromNumberList(mNumberHistory);

        editor.putString(numberHistoryKey, historyString);

        editor.apply();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.show_history) {
            Utils.showInfoDialog (MainActivity.this,
                    "History", mNumberHistory.toString());
            return true;
        } else if (id == R.id.clear_history) {
            mNumberHistory.clear();
            return true;
        } else if (id == R.id.about) {
            mSnackBar.setText(getString(R.string.about_string)).show();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}