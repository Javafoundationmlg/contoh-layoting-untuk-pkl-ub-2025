package com.javafoundation.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

import com.javafoundation.myapplication.adapters.SlideAdapter;
import com.javafoundation.myapplication.models.SlideModel;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ViewPager viewPager;
    private SlideAdapter slideAdapter;
    private ImageView[] indicators;
    private Button btnGetStarted;
    private LinearLayout btnNext, btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize ViewPager and Buttons
        viewPager = findViewById(R.id.viewPager);
        indicators = new ImageView[] {
                findViewById(R.id.indicator1),
                findViewById(R.id.indicator2),
                findViewById(R.id.indicator3)
        };

        btnNext = findViewById(R.id.btnNext);
        btnBack = findViewById(R.id.btnBack);
        btnGetStarted = findViewById(R.id.btnGetStarted);

        // Setup data slide
        List<SlideModel> slides = new ArrayList<>();
        slides.add(new SlideModel(R.drawable.img1, "Lorem Ipsum is simply dummy", "Lorem Ipsum is simply dummy text of the printing and typesetting industry."));
        slides.add(new SlideModel(R.drawable.img1, "Dolor Sit Amet", "Lorem Ipsum has been the industry's standard dummy text ever since the 1500s."));
        slides.add(new SlideModel(R.drawable.img1, "Consectetur Adipiscing", "It has survived not only five centuries, but also the leap into electronic typesetting."));

        // Pass data to SlideAdapter
        slideAdapter = new SlideAdapter(this, slides);
        viewPager.setAdapter(slideAdapter);

        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override
            public void onPageSelected(int position) {
                updateIndicators(position);
                updateButtons(position);
            }

            @Override
            public void onPageScrollStateChanged(int state) {
            }
        });

        // Handle Next button click
        btnNext.setOnClickListener(v -> {
            int nextItem = viewPager.getCurrentItem() + 1;
            if (nextItem < slideAdapter.getCount()) {
                viewPager.setCurrentItem(nextItem);
            }
        });

        // Handle Back button click
        btnBack.setOnClickListener(v -> {
            int prevItem = viewPager.getCurrentItem() - 1;
            if (prevItem >= 0) {
                viewPager.setCurrentItem(prevItem);
            }
        });

        // Handle Get Started button click
        btnGetStarted.setOnClickListener(v -> {
            finish(); // Close this activity or start another one
        });
    }

    private void updateIndicators(int position) {
        for (int i = 0; i < indicators.length; i++) {
            if (i == position) {
                indicators[i].setBackgroundResource(R.drawable.circle_yellow);  // active
            } else {
                indicators[i].setBackgroundResource(R.drawable.circle_white);   // inactive
            }
        }
    }

    private void updateButtons(int position) {
        if (position == 0) {
            btnBack.setVisibility(View.GONE);
            btnNext.setVisibility(View.VISIBLE);
            btnGetStarted.setVisibility(View.GONE);
        } else if (position == 1 || position == 2) {
            btnBack.setVisibility(View.VISIBLE);
            btnNext.setVisibility(View.VISIBLE);
            btnGetStarted.setVisibility(View.GONE);
        } else if (position == 3) {
            btnBack.setVisibility(View.GONE);
            btnNext.setVisibility(View.GONE);
            btnGetStarted.setVisibility(View.VISIBLE);
        }
    }
}

