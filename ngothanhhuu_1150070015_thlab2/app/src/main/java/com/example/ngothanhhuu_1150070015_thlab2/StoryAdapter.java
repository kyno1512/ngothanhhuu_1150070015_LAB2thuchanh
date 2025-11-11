package com.example.ngothanhhuu_1150070015_thlab2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class StoryAdapter extends RecyclerView.Adapter<StoryAdapter.StoryVH> {

	public interface StoryListener {
		void onStoryClicked(StoryEntity story);
	}

	private final ArrayList<StoryEntity> data;
	private final StoryListener listener;

	public StoryAdapter(ArrayList<StoryEntity> data, StoryListener listener) {
		this.data = data;
		this.listener = listener;
	}

	@NonNull
	@Override
	public StoryVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
		View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_story, parent, false);
		return new StoryVH(v);
	}

	@Override
	public void onBindViewHolder(@NonNull StoryVH holder, int position) {
		StoryEntity story = data.get(position);
		holder.tvTitle.setText(story.getTitle());
		holder.tvDesc.setText(story.getContent());
		holder.itemView.setOnClickListener(v -> {
			if (listener != null) listener.onStoryClicked(story);
		});
	}

	@Override
	public int getItemCount() {
		return data == null ? 0 : data.size();
	}

	static class StoryVH extends RecyclerView.ViewHolder {
		final TextView tvTitle;
		final TextView tvDesc;
		StoryVH(@NonNull View itemView) {
			super(itemView);
			tvTitle = itemView.findViewById(R.id.tv_story_title);
			tvDesc = itemView.findViewById(R.id.tv_story_desc);
		}
	}
}


