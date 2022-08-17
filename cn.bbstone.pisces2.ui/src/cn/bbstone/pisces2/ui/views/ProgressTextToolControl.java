//package cn.bbstone.pisces2.ui.views;
//
//
//import javax.annotation.PostConstruct;
//import javax.inject.Inject;
//
//import org.eclipse.swt.SWT;
//import org.eclipse.swt.widgets.Composite;
//import org.eclipse.swt.widgets.Text;
//
//public class ProgressTextToolControl {
//	
//	private Text progressText;
//	
//	@Inject
//	public ProgressTextToolControl() {
//		
//	}
//	
//	@PostConstruct
//	public void createGui(Composite parent) {
//		progressText = new Text(parent, SWT.BORDER | SWT.READ_ONLY);
//		
////		FormData fd_text = new FormData();
////		fd_text.top = new FormAttachment(0, 0);
////		fd_text.left = new FormAttachment(0, 500);
////		fd_text.right = new FormAttachment(0, 10);
////		progressText.setLayoutData(fd_text);
////		progressText.setTextLimit(600);
//		progressText.setText("start loading ...");
////		progressText.setText("start loading ...hello...................xx.....................OK");
//	}
//	
//	public void setProgressText(String info) {
//		progressText.setText(info);
//	}
//}