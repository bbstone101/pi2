package cn.bbstone.pisces2.ui.views;

import javax.annotation.PostConstruct;

import org.eclipse.swt.SWT;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Text;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TestToolControl {
	private static Logger log = LoggerFactory.getLogger(TestToolControl.class);
	
	private Text textField;
	@PostConstruct
	public void createGui(Composite parent) {
		textField = new Text(parent, SWT.BORDER | SWT.READ_ONLY);
		textField.setText("test.............................hello.........xxx..........................OK");
		log.info("only test");
	}
}