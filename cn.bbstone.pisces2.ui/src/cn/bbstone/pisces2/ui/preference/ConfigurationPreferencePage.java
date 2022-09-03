package cn.bbstone.pisces2.ui.preference;

import org.eclipse.jface.preference.BooleanFieldEditor;
import org.eclipse.jface.preference.DirectoryFieldEditor;
import org.eclipse.jface.preference.FieldEditor;
import org.eclipse.jface.preference.FieldEditorPreferencePage;
import org.eclipse.jface.preference.IntegerFieldEditor;
import org.eclipse.jface.preference.RadioGroupFieldEditor;
import org.eclipse.jface.preference.StringFieldEditor;
import org.eclipse.jface.util.IPropertyChangeListener;
import org.eclipse.jface.util.PropertyChangeEvent;
import org.eclipse.swt.widgets.Composite;

import ch.qos.logback.core.net.server.Client;
import cn.bbstone.pisces2.ui.base.Pi2ContextUtil;
import cn.bbstone.pisces2.ui.base.UIConst;

public class ConfigurationPreferencePage extends FieldEditorPreferencePage {

	// ----- preference name
	private static final String RUN_AS = "run_as";
	// server
	private static final String SERVER_PORT = "server_port";
	private static final String SERVER_HOST = "server_host";
	private static final String SERVER_FILE_FILTER = "server_file_filter";
	private static final String SERVER_ROOT_PATH = "server_root_path";

	private RadioGroupFieldEditor runAsFieldEditor;

	// common fields
	private IntegerFieldEditor serverPort;
	private FieldEditor serverHost;
	private FieldEditor fileFilter;
	// server special fields
	private FieldEditor serverRoot;

	// client special fields
	private FieldEditor clientRoot;
	private FieldEditor clientTempFilePostfix;
	private FieldEditor clientFileOverwrite;
	private IntegerFieldEditor clientConnNum;
	private FieldEditor clientRecvBuff;

	private Composite fieldEditorParent;

	public ConfigurationPreferencePage() {
		super(GRID);
	}

	@Override
	protected void createFieldEditors() {
		fieldEditorParent = getFieldEditorParent();
		//
		runAsFieldEditor = new RadioGroupFieldEditor(FieldInfoEnum.RUN_AS.getPreferenceName(),
				FieldInfoEnum.RUN_AS.getLabelText(), 2,
				new String[][] {
						{ FieldInfoEnum.RUN_AS_SERVER.getLabelText(), FieldInfoEnum.RUN_AS_SERVER.getPreferenceName() },
						{ FieldInfoEnum.RUN_AS_CLIENT.getLabelText(),
								FieldInfoEnum.RUN_AS_CLIENT.getPreferenceName() } },
				fieldEditorParent, false);
		addField(runAsFieldEditor);

		// --- common(required by server and client)
		serverPort = new IntegerFieldEditor(FieldInfoEnum.SERVER_PORT.getPreferenceName(),
				FieldInfoEnum.SERVER_PORT.getLabelText(), fieldEditorParent);
		serverPort.setValidRange(1, 65535); // portNum from 1 to 65535
		addField(serverPort);

		serverHost = new StringFieldEditor(FieldInfoEnum.SERVER_HOST.getPreferenceName(),
				FieldInfoEnum.SERVER_HOST.getLabelText(), 20, fieldEditorParent);
		addField(serverHost);

		// max 500 characters
		fileFilter = new StringFieldEditor(FieldInfoEnum.FLI_FILTER.getPreferenceName(),
				FieldInfoEnum.FLI_FILTER.getLabelText(), 50, fieldEditorParent);
		addField(fileFilter);

		// ---- server only
		serverRoot = new DirectoryFieldEditor(FieldInfoEnum.SERVER_ROOT.getPreferenceName(),
				FieldInfoEnum.SERVER_ROOT.getLabelText(), fieldEditorParent);
		addField(serverRoot);

		// ----- client only
		clientTempFilePostfix = new StringFieldEditor(FieldInfoEnum.CLIENT_FILE_TEMP_POSTFIX.getPreferenceName(),
				FieldInfoEnum.CLIENT_FILE_TEMP_POSTFIX.getLabelText(), 10, fieldEditorParent);
		addField(clientTempFilePostfix);
		
		clientFileOverwrite = new BooleanFieldEditor(FieldInfoEnum.CLIENT_FILE_OVERWRITE.getPreferenceName(),
				FieldInfoEnum.CLIENT_FILE_OVERWRITE.getLabelText(), BooleanFieldEditor.SEPARATE_LABEL, fieldEditorParent);
		addField(clientFileOverwrite);
		addField(clientFileOverwrite);
		
		clientConnNum = new IntegerFieldEditor(FieldInfoEnum.CLIENT_CONN_NUM.getPreferenceName(),
				FieldInfoEnum.CLIENT_CONN_NUM.getLabelText(), fieldEditorParent);
		clientConnNum.setValidRange(1, 100);
		addField(clientConnNum);
		
		clientRecvBuff = new StringFieldEditor(FieldInfoEnum.CLIENT_RECV_BUFF.getPreferenceName(),
				FieldInfoEnum.CLIENT_RECV_BUFF.getLabelText(), 10, fieldEditorParent);
		addField(clientRecvBuff);
		
		clientRoot = new DirectoryFieldEditor(FieldInfoEnum.CLIENT_ROOT.getPreferenceName(),
				FieldInfoEnum.CLIENT_ROOT.getLabelText(), fieldEditorParent);
		addField(clientRoot);
		
		String selectedRunAs = runAsFieldEditor.getSelectionValue();
		// null means first time run Pi2, no runAs radio button selected, make it default run as server
		if (selectedRunAs == null || UIConst.RUN_AS_SERVER.equals(selectedRunAs)) {
			enableServerFiledEditors();
			disableClientFieldEditors();
		} else {
			enableClientFiledEditors();
			disableServerFieldEditors();
		}
		
		if (Pi2ContextUtil.isRunning()) {
			runAsFieldEditor.setEnabled(false, fieldEditorParent);
		}
		
//		addField(new ComboFieldEditor("prefCombo", "A combo field",
//				new String[][] { { "display1", "value1" }, { "display2", "value2" } }, getFieldEditorParent()));
//		addField(new ColorFieldEditor("prefColor", "Color for table items : ", getFieldEditorParent()));
//		addField(new BooleanFieldEditor("prefBoolean", "A boolean : ", getFieldEditorParent()));
//		addField(new StringFieldEditor("prefString", "A string : ", getFieldEditorParent()));

	}

	private void enableClientFiledEditors() {
		clientTempFilePostfix.setEnabled(true, fieldEditorParent);
		clientFileOverwrite.setEnabled(true, fieldEditorParent);
		clientConnNum.setEnabled(true, fieldEditorParent);
		clientRecvBuff.setEnabled(true, fieldEditorParent);
		clientRoot.setEnabled(true, fieldEditorParent);
	}

	private void disableClientFieldEditors() {
		clientTempFilePostfix.setEnabled(false, fieldEditorParent);
		clientFileOverwrite.setEnabled(false, fieldEditorParent);
		clientConnNum.setEnabled(false, fieldEditorParent);
		clientRecvBuff.setEnabled(false, fieldEditorParent);
		clientRoot.setEnabled(false, fieldEditorParent);
	}

	private void enableServerFiledEditors() {
		serverRoot.setEnabled(true, fieldEditorParent);
	}

	private void disableServerFieldEditors() {
		serverRoot.setEnabled(false, fieldEditorParent);
	}

	@Override
	public void propertyChange(PropertyChangeEvent event) {
		super.propertyChange(event);
		Object source = event.getSource();
		// check source whether is expected
		if (source instanceof RadioGroupFieldEditor) {
			RadioGroupFieldEditor fe = (RadioGroupFieldEditor) source;
			// check preference name whether is expected
			if (RUN_AS.equals(fe.getPreferenceName())) {
				String newValue = (String) event.getNewValue();
				// value really change
				if (!event.getNewValue().equals(event.getOldValue())) {
					if (UIConst.RUN_AS_SERVER.equals(newValue)) {
						disableClientFieldEditors();
						enableServerFiledEditors();
					} else {
						disableServerFieldEditors();
						enableClientFiledEditors();
					}
				}
			}
		}
	}

}
