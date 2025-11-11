package com.example.ngothanhhuu_1150070015_thlab2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

	private final Map<String, ArrayList<StoryEntity>> topicToStories = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
		initData();
        showFrg(new M000SplashFrg());
    }

    private void showFrg(Fragment frg) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.ln_main, frg)
                .commit();
    }

    public void gotoM001Screen() {
		M001TopicFrg frg = new M001TopicFrg();
		getSupportFragmentManager()
				.beginTransaction()
				.replace(R.id.ln_main, frg)
				.commit();
    }

	public void gotoM002Screen(String topicName) {
		M002StoryFrg frg = M002StoryFrg.newInstance(topicName);
		getSupportFragmentManager()
				.beginTransaction()
				.replace(R.id.ln_main, frg)
				.addToBackStack(null)
				.commit();
	}

    public void backToM001Screen() {
        gotoM001Screen();
    }

	public void gotoM003Screen(ArrayList<StoryEntity> listStory, StoryEntity story){
		int index = 0;
		if (listStory != null && story != null) {
			for (int i = 0; i < listStory.size(); i++) {
				if (story.equals(listStory.get(i))) {
					index = i;
					break;
				}
			}
		}
		M003DetailFrg frg = M003DetailFrg.newInstance(listStory, index);
		getSupportFragmentManager()
				.beginTransaction()
				.replace(R.id.ln_main, frg)
				.addToBackStack(null)
				.commit();
    }

	public ArrayList<String> getTopics() {
		return new ArrayList<>(topicToStories.keySet());
	}

	public ArrayList<StoryEntity> getStoriesByTopic(String topic) {
		ArrayList<StoryEntity> list = topicToStories.get(topic);
		return list == null ? new ArrayList<>() : new ArrayList<>(list);
	}

	private void initData() {
		List<String> topics = Arrays.asList("Học đường", "Việc học", "Gia đình");

		for (String topic : topics) {
			ArrayList<StoryEntity> stories = new ArrayList<>();
			if ("Học đường".equals(topic)) {
				stories.add(new StoryEntity(topic, "Đi học muộn 1", "Thầy: Tại sao em đi học muộn?\nTrò: Vì chuông báo thức của em dậy trễ ạ."));
			} else if ("Việc học".equals(topic)) {
				stories.add(new StoryEntity(topic, "Nằm mơ đi học", "Cô giáo: Sao hôm nay em đi học muộn?\nHọc sinh: Em mơ thấy đang ở trường nên dậy trễ để khỏi học hai buổi!"));
			} else if ("Gia đình".equals(topic)) {
				stories.add(new StoryEntity(topic, "Rửa bát nhanh nhất", "Mẹ: Con rửa bát chưa?\nCon: Con đang suy nghĩ cách rửa nhanh nhất ạ!"));
			}
			topicToStories.put(topic, stories);
		}
	}
}
