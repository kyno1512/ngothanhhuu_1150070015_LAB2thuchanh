package com.example.ngothanhhuu_1150070015_thlab2;

import android.os.Bundle;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class M003DetailFrg extends Fragment {

	private static final String ARG_LIST = "arg_list";
	private static final String ARG_INDEX = "arg_index";

	private java.util.ArrayList<StoryEntity> stories;
	private int currentIndex;

	private TextView tvTitle;
	private TextView tvContent;

	public static M003DetailFrg newInstance(java.util.ArrayList<StoryEntity> stories, int index) {
		M003DetailFrg frg = new M003DetailFrg();
		Bundle b = new Bundle();
		b.putSerializable(ARG_LIST, stories);
		b.putInt(ARG_INDEX, index);
		frg.setArguments(b);
		return frg;
	}

	@Override
	public void onCreate(@Nullable Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		if (getArguments() != null) {
			//noinspection unchecked
			stories = (java.util.ArrayList<StoryEntity>) getArguments().getSerializable(ARG_LIST);
			currentIndex = getArguments().getInt(ARG_INDEX, 0);
		}
	}

	@Nullable
	@Override
	public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
		View v = inflater.inflate(R.layout.m003_frg_detail, container, false);
		tvTitle = v.findViewById(R.id.tv_title);
		tvContent = v.findViewById(R.id.tv_content);
		updateUI();

		GestureDetector detector = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() {
			private static final int SWIPE_THRESHOLD = 80;
			private static final int SWIPE_VELOCITY_THRESHOLD = 80;

			@Override
			public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
				if (e1 == null || e2 == null) return false;
				float diffX = e2.getX() - e1.getX();
				float absDiffX = Math.abs(diffX);
				float absVelX = Math.abs(velocityX);
				if (absDiffX > SWIPE_THRESHOLD && absVelX > SWIPE_VELOCITY_THRESHOLD) {
					if (diffX < 0) {
						nextStory();
					} else {
						prevStory();
					}
					return true;
				}
				return false;
			}
		});
		v.setOnTouchListener((view, motionEvent) -> detector.onTouchEvent(motionEvent));
		return v;
	}

	private void updateUI() {
		if (stories == null || stories.isEmpty()) return;
		if (currentIndex < 0) currentIndex = 0;
		if (currentIndex >= stories.size()) currentIndex = stories.size() - 1;
		StoryEntity s = stories.get(currentIndex);
		tvTitle.setText(s.getTitle());
		tvContent.setText(s.getContent());
	}

	private void nextStory() {
		if (stories == null || stories.isEmpty()) return;
		currentIndex = (currentIndex + 1) % stories.size();
		updateUI();
	}

	private void prevStory() {
		if (stories == null || stories.isEmpty()) return;
		currentIndex = (currentIndex - 1 + stories.size()) % stories.size();
		updateUI();
	}
}


