package tralistman.model;

import com.ckeditor.CKEditorConfig;
import tralistman.config.CkEditor;

public class CkEditorData {
	public CKEditorConfig getCkDescription() {
		CKEditorConfig ckDescription = new CKEditorConfig();
		ckDescription = CkEditor.createConfig();
		ckDescription.addConfigValue("width", "700");
		ckDescription.addConfigValue("height", "350");
		return ckDescription;
	}

	public CKEditorConfig getCkSupplied() {
		CKEditorConfig ckSupplied = new CKEditorConfig();
		ckSupplied = CkEditor.createConfig();
		ckSupplied.addConfigValue("width", "700");
		ckSupplied.addConfigValue("height", "150px");
		return ckSupplied;
	}
	
	public CKEditorConfig getCkSubtitle() {
		CKEditorConfig ckSubtitle = new CKEditorConfig();
		ckSubtitle = CkEditor.createConfig2();
		ckSubtitle.addConfigValue("width", "700");
		ckSubtitle.addConfigValue("height", "150px");
		return ckSubtitle;
	}
}
