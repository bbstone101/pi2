package cn.bbstone.pisces2.ui.parts;

import javax.annotation.PostConstruct;
import javax.inject.Inject;

import org.eclipse.swt.SWT;
import org.eclipse.swt.layout.FormAttachment;
import org.eclipse.swt.layout.FormData;
import org.eclipse.swt.layout.FormLayout;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.Text;
//import org.eclipse.wb.swt.SWTResourceManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import cn.bbstone.pisces2.model.Savepoint;
import cn.bbstone.pisces2.service.SavepointService;
import cn.bbstone.pisces2.ui.base.SWTResourceManager;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;

public class SavePointPart {
	private static Logger log = LoggerFactory.getLogger(SavePointPart.class);
	
	private Text txtChecksum;
	private Text txtCount;
	private Text txtFileNo;
	private Text txtUpdateTime;

	@Inject
	private SavepointService savepointService;
	
	public SavePointPart() {
//		System.out.println(this.getClass().getSimpleName() + " constructed");
		log.info((this.getClass().getSimpleName() + " constructed"));
	}

	@PostConstruct
	public void createControls(Composite parent) {
		parent.setLayout(new FormLayout());
		
		Label lblFliidx = new Label(parent, SWT.NONE);
		FormData fd_lblFliidx = new FormData();
		fd_lblFliidx.top = new FormAttachment(0, 11);
		fd_lblFliidx.left = new FormAttachment(0, 10);
		lblFliidx.setLayoutData(fd_lblFliidx);
		lblFliidx.setText("校验码：");
		
		txtChecksum = new Text(parent, SWT.BORDER | SWT.READ_ONLY);
		FormData fd_text = new FormData();
		fd_text.top = new FormAttachment(0, 10);
		fd_text.left = new FormAttachment(0, 99);
		fd_text.right = new FormAttachment(0, 351);
		txtChecksum.setLayoutData(fd_text);
		txtChecksum.setBackground(SWTResourceManager.getColor(SWT.COLOR_WHITE));
		txtChecksum.setEditable(false);
		
		Label lblCount = new Label(parent, SWT.NONE);
		FormData fd_lblCount = new FormData();
		fd_lblCount.top = new FormAttachment(0, 35);
		fd_lblCount.left = new FormAttachment(0, 10);
		lblCount.setLayoutData(fd_lblCount);
		lblCount.setText("文件总数：");
		
		txtCount = new Text(parent, SWT.BORDER);
		FormData fd_txtCount = new FormData();
		fd_txtCount.top = new FormAttachment(0, 34);
		fd_txtCount.left = new FormAttachment(0, 99);
		fd_txtCount.right = new FormAttachment(0, 226);
		txtCount.setLayoutData(fd_txtCount);
		txtCount.setBackground(SWTResourceManager.getColor(SWT.COLOR_WHITE));
		txtCount.setEditable(false);
		
		Label lblFileNo = new Label(parent, SWT.NONE);
		FormData fd_lblFileNo = new FormData();
		fd_lblFileNo.top = new FormAttachment(0, 61);
		fd_lblFileNo.left = new FormAttachment(0, 10);
		lblFileNo.setLayoutData(fd_lblFileNo);
		lblFileNo.setText("当前文件行号：");
		
		txtFileNo = new Text(parent, SWT.BORDER);
		FormData fd_txtFileNo = new FormData();
		fd_txtFileNo.top = new FormAttachment(0, 58);
		fd_txtFileNo.left = new FormAttachment(0, 99);
		fd_txtFileNo.right = new FormAttachment(0, 226);
		txtFileNo.setLayoutData(fd_txtFileNo);
		txtFileNo.setBackground(SWTResourceManager.getColor(SWT.COLOR_WHITE));
		txtFileNo.setEditable(false);
		
		Label lblUpdateTime = new Label(parent, SWT.NONE);
		FormData fd_lblUpdateTime = new FormData();
		fd_lblUpdateTime.left = new FormAttachment(lblFliidx, 0, SWT.LEFT);
		lblUpdateTime.setLayoutData(fd_lblUpdateTime);
		lblUpdateTime.setText("最近更新时间：");
		
		txtUpdateTime = new Text(parent, SWT.BORDER);
		fd_lblUpdateTime.top = new FormAttachment(txtUpdateTime, 2, SWT.TOP);
		FormData fd_txtUpdateTime = new FormData();
		fd_txtUpdateTime.top = new FormAttachment(0, 82);
		fd_txtUpdateTime.right = new FormAttachment(txtChecksum, -77, SWT.RIGHT);
		fd_txtUpdateTime.left = new FormAttachment(0, 99);
		txtUpdateTime.setLayoutData(fd_txtUpdateTime);
		txtUpdateTime.setBackground(SWTResourceManager.getColor(SWT.COLOR_WHITE));
		txtUpdateTime.setEditable(false);
		
		Label label = new Label(parent, SWT.SEPARATOR | SWT.HORIZONTAL);
		FormData fd_label = new FormData();
		fd_label.top = new FormAttachment(lblCount, -2, SWT.TOP);
		fd_label.right = new FormAttachment(lblFileNo, 0, SWT.RIGHT);
		fd_label.bottom = new FormAttachment(lblCount, -1);
		fd_label.left = new FormAttachment(lblFliidx, 0, SWT.LEFT);
		label.setLayoutData(fd_label);
		
		Label label_1 = new Label(parent, SWT.SEPARATOR | SWT.HORIZONTAL);
		FormData fd_label_1 = new FormData();
		fd_label_1.bottom = new FormAttachment(lblCount, 7, SWT.BOTTOM);
		fd_label_1.top = new FormAttachment(lblCount, 6);
		fd_label_1.right = new FormAttachment(0, 94);
		fd_label_1.left = new FormAttachment(0, 10);
		label_1.setLayoutData(fd_label_1);
		
		Label label_2 = new Label(parent, SWT.SEPARATOR | SWT.HORIZONTAL);
		FormData fd_label_2 = new FormData();
		fd_label_2.top = new FormAttachment(lblFileNo, 6);
		fd_label_2.right = new FormAttachment(lblFileNo, 0, SWT.RIGHT);
		fd_label_2.bottom = new FormAttachment(lblUpdateTime);
		fd_label_2.left = new FormAttachment(lblFliidx, 0, SWT.LEFT);
		label_2.setLayoutData(fd_label_2);
		
		Label label_3 = new Label(parent, SWT.SEPARATOR | SWT.HORIZONTAL);
		FormData fd_label_3 = new FormData();
		fd_label_3.bottom = new FormAttachment(lblUpdateTime, 7, SWT.BOTTOM);
		fd_label_3.top = new FormAttachment(lblUpdateTime, 6);
		fd_label_3.right = new FormAttachment(0, 94);
		fd_label_3.left = new FormAttachment(0, 10);
		label_3.setLayoutData(fd_label_3);
//		System.out.println(this.getClass().getSimpleName() + " @PostConstruct method called.");
		log.info(this.getClass().getSimpleName() + " @PostConstruct method called.");
		
		
//		initFormData();
	}
	
	private void initFormData() {
		Savepoint sp = savepointService.load();
		txtChecksum.setText(sp.getChecksum());
		txtCount.setText(String.valueOf(sp.getCount()));
		txtFileNo.setText(String.valueOf(sp.getFileNo()));
		txtUpdateTime.setText(longToDateStr(sp.getUpdateTime()));
		
	}
	
	private String longToDateStr(long time) {
		DateTime date = DateUtil.date(time);
		return DateUtil.formatDateTime(date);
	}
}
