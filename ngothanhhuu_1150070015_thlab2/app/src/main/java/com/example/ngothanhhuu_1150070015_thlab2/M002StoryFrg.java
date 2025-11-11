package com.example.ngothanhhuu_1150070015_thlab2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class M002StoryFrg extends Fragment implements StoryAdapter.StoryListener {

	private static final String ARG_TOPIC = "arg_topic";
	private String topic;
	private ArrayList<StoryEntity> stories = new ArrayList<>();

	public static M002StoryFrg newInstance(String topic) {
		M002StoryFrg frg = new M002StoryFrg();
		Bundle b = new Bundle();
		b.putString(ARG_TOPIC, topic);
		frg.setArguments(b);
		return frg;
	}

	@Override
	public void onCreate(@Nullable Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		if (getArguments() != null) {
			topic = getArguments().getString(ARG_TOPIC, "");
		}
	}

	@Nullable
	@Override
	public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
		View v = inflater.inflate(R.layout.m002_frg_story, container, false);
		RecyclerView rv = v.findViewById(R.id.rv_stories);
		rv.setLayoutManager(new LinearLayoutManager(getContext()));
		stories = ((MainActivity) requireActivity()).getStoriesByTopic(topic);
		StoryAdapter adapter = new StoryAdapter(stories, this);
		rv.setAdapter(adapter);
		return v;
	}

	@Override
	public void onStoryClicked(StoryEntity story) {
		((MainActivity) requireActivity()).gotoM003Screen(stories, story);
	}
}


