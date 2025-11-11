package com.example.ngothanhhuu_1150070015_thlab2;

import java.io.Serializable;
import java.util.Objects;

public class StoryEntity implements Serializable {
	private final String topic;
	private final String title;
	private final String content;

	public StoryEntity(String topic, String title, String content) {
		this.topic = topic;
		this.title = title;
		this.content = content;
	}

	public String getTopic() {
		return topic;
	}

	public String getTitle() {
		return title;
	}

	public String getContent() {
		return content;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		StoryEntity that = (StoryEntity) o;
		return Objects.equals(topic, that.topic) &&
				Objects.equals(title, that.title) &&
				Objects.equals(content, that.content);
	}

	@Override
	public int hashCode() {
		return Objects.hash(topic, title, content);
	}
}


