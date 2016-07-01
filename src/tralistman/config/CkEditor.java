package tralistman.config;

import java.util.ArrayList;
import java.util.List;

import com.ckeditor.CKEditorConfig;

public class CkEditor {
	public static CKEditorConfig createConfig() {
		
		CKEditorConfig config = new CKEditorConfig();
		List<List<String>> list = new ArrayList<List<String>>();
		List<String> subList = new ArrayList<String>();
		subList.add("Source");
		subList.add("-");
		subList.add("Bold");
		subList.add("Italic");
		subList.add("BulletedList");
		list.add(subList);
		config.addConfigValue("toolbar", list);

		return config;
	}
	
	public static CKEditorConfig createConfig2() {
		CKEditorConfig config = new CKEditorConfig();
		List<List<String>> list = new ArrayList<List<String>>();
		List<String> subList = new ArrayList<String>();
		subList.add("Source");
		subList.add("-");
		subList.add("Bold");
		subList.add("Italic");
		subList.add("BulletedList");
		list.add(subList);
		config.addConfigValue("toolbar", list);

		return config;
	}

}
