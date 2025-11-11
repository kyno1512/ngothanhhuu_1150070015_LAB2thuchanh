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

public class M001TopicFrg extends Fragment implements TopicAdapter.TopicListener {

	@Nullable
	@Override
	public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
		View v = inflater.inflate(R.layout.m001_frg_topic, container, false);
		RecyclerView rv = v.findViewById(R.id.rv_topics);
		rv.setLayoutManager(new LinearLayoutManager(getContext()));
		ArrayList<String> topics = ((MainActivity) requireActivity()).getTopics();
		TopicAdapter adapter = new TopicAdapter(topics, this);
		rv.setAdapter(adapter);
		return v;
	}

	@Override
	public void onTopicClicked(String topic) {
		((MainActivity) requireActivity()).gotoM002Screen(topic);
	}
}


