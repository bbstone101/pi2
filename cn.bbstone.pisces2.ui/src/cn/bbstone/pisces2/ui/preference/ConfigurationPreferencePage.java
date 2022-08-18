package cn.bbstone.pisces2.ui.preference;

import org.eclipse.jface.preference.FieldEditorPreferencePage;
import org.eclipse.jface.preference.RadioGroupFieldEditor;
import org.eclipse.jface.preference.StringFieldEditor;

public class ConfigurationPreferencePage extends FieldEditorPreferencePage {

	public ConfigurationPreferencePage() {
		super(GRID);
	}
	
	@Override
	protected void createFieldEditors() {
		addField(new StringFieldEditor("port", "端口 : ", 10, getFieldEditorParent()));
		addField(new StringFieldEditor("host", "主机IP : ", 20, getFieldEditorParent()));
		addField(new StringFieldEditor("fileFilter", "过滤器 : ", getFieldEditorParent()));
		addField(new StringFieldEditor("rootPath", "根路径 : ", getFieldEditorParent()));
		addField(new RadioGroupFieldEditor("runMode", "运行模式 : ", 2, 
					new String[][] {{"Server", "server"}, {"Client", "client"}}, getFieldEditorParent()));
		
		
//		addField(new ComboFieldEditor("prefCombo", "A combo field",
//				new String[][] { { "display1", "value1" }, { "display2", "value2" } }, getFieldEditorParent()));
//		addField(new ColorFieldEditor("prefColor", "Color for table items : ", getFieldEditorParent()));
//		addField(new BooleanFieldEditor("prefBoolean", "A boolean : ", getFieldEditorParent()));
//		addField(new StringFieldEditor("prefString", "A string : ", getFieldEditorParent()));

	}

}
