package com.example.assignmentone;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class DetailActivity extends Activity {
    static final String EXTRA_TOPIC_INDEX = "com.example.assignmentone.TOPIC_INDEX";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        Resources resources = getResources();
        String[] titles = resources.getStringArray(R.array.string_array_titles);
        String[] content = resources.getStringArray(R.array.string_array_content);
        String[] imageNames = resources.getStringArray(R.array.string_array_images);
        // The selected index links the label, title, body, and icon.
        int requested = getIntent().getIntExtra(EXTRA_TOPIC_INDEX, 0);
        int index = Math.max(0, Math.min(requested, titles.length - 1));

        int image = resources.getIdentifier(imageNames[index].trim(), "drawable", getPackageName());
        ((ImageView) findViewById(R.id.topic_image)).setImageResource(image);
        ((TextView) findViewById(R.id.topic_name)).setText(MainActivity.topicLabel(index));
        ((TextView) findViewById(R.id.detail_title)).setText(titles[index].trim());
        ((TextView) findViewById(R.id.detail_content)).setText(content[index].trim());
    }
}
