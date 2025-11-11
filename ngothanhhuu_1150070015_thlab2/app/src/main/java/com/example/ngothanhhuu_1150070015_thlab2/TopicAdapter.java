package com.example.ngothanhhuu_1150070015_thlab2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class TopicAdapter extends RecyclerView.Adapter<TopicAdapter.TopicVH> {

	public interface TopicListener {
		void onTopicClicked(String topic);
	}

	private final ArrayList<String> data;
	private final TopicListener listener;

	public TopicAdapter(ArrayList<String> data, TopicListener listener) {
		this.data = data;
		this.listener = listener;
	}

	@NonNull
	@Override
	public TopicVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
		View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_topic, parent, false);
		return new TopicVH(v);
	}

	@Override
	public void onBindViewHolder(@NonNull TopicVH holder, int position) {
		String topic = data.get(position);
		holder.tvTopic.setText(topic);
		holder.itemView.setOnClickListener(v -> {
			if (listener != null) listener.onTopicClicked(topic);
		});
	}

	@Override
	public int getItemCount() {
		return data == null ? 0 : data.size();
	}

	static class TopicVH extends RecyclerView.ViewHolder {
		final TextView tvTopic;
		TopicVH(@NonNull View itemView) {
			super(itemView);
			tvTopic = itemView.findViewById(R.id.tv_topic);
		}
	}
}


