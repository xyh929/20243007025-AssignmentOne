package com.example.assignmentone;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import android.content.Intent;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void onFacilitiesClick(View view) {
        showTopic(0);
    }

    public void onEventsClick(View view) {
        showTopic(1);
    }

    public void onClubsClick(View view) {
        showTopic(2);
    }

    public void onSupportClick(View view) {
        showTopic(3);
    }

    private void showTopic(int topicIndex) {
        int[] labels = {R.string.facilities, R.string.events, R.string.clubs, R.string.support};
        Toast.makeText(this, getString(R.string.topic_clicked, getString(labels[topicIndex])),
                Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra(DetailActivity.EXTRA_TOPIC_INDEX, topicIndex);
        startActivity(intent);
    }
}
