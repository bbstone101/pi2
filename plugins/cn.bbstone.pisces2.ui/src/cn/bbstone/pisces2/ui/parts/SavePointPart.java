package cn.bbstone.pisces2.ui.parts;

import javax.annotation.PostConstruct;
import javax.inject.Inject;

import org.eclipse.e4.core.di.annotations.Optional;
import org.eclipse.e4.core.services.events.IEventBroker;
import org.eclipse.e4.ui.di.UIEventTopic;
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

import cn.bbstone.pisces2.cmm.Pi2ContextUtil;
import cn.bbstone.pisces2.cmm.RunModeEnum;
import cn.bbstone.pisces2.cmm.UIConst;
import cn.bbstone.pisces2.listener.OpEnum;
import cn.bbstone.pisces2.model.Savepoint;
import cn.bbstone.pisces2.service.SavepointService;
import cn.bbstone.pisces2.ui.base.SWTResourceManager;
import cn.bbstone.pisces2.ui.base.enums.CmdEnum;
import cn.bbstone.pisces2.ui.base.notify.Pi2Events;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;

public class SavePointPart {
	private static Logger log = LoggerFactory.getLogger(SavePointPart.class);

	private Text txtChecksum;
	private Text txtCount;
	private Text txtFileNo;
	private Text txtUpdateTime;

	@Inject
	IEventBroker eventBroker;

	@Inject
	private SavepointService savepointService;

	public SavePointPart() {
//		System.out.println(this.getClass().getSimpleName() + " constructed");
		log.info((this.getClass().getSimpleName() + " constructed")); //$NON-NLS-1$
	}

	@PostConstruct
	public void createControls(Composite parent) {
		parent.setLayout(new FormLayout());

		Label lblFliidx = new Label(parent, SWT.NONE);
		lblFliidx.setAlignment(SWT.RIGHT);
		FormData fd_lblFliidx = new FormData();
		fd_lblFliidx.top = new FormAttachment(0, 12);
		fd_lblFliidx.right = new FormAttachment(0, 81);
		fd_lblFliidx.left = new FormAttachment(0);
		lblFliidx.setLayoutData(fd_lblFliidx);
		lblFliidx.setText(Messages.SavePointPart_checksum);

		txtChecksum = new Text(parent, SWT.BORDER | SWT.READ_ONLY);
		FormData fd_text = new FormData();
		fd_text.left = new FormAttachment(lblFliidx, 17);
		fd_text.right = new FormAttachment(100, -10);
		fd_text.top = new FormAttachment(0, 10);
		txtChecksum.setLayoutData(fd_text);
		txtChecksum.setBackground(SWTResourceManager.getColor(SWT.COLOR_WHITE));
		txtChecksum.setEditable(false);

		Label lblCount = new Label(parent, SWT.NONE);
		fd_lblFliidx.bottom = new FormAttachment(lblCount, -12);
		lblCount.setAlignment(SWT.RIGHT);
		FormData fd_lblCount = new FormData();
		fd_lblCount.right = new FormAttachment(lblFliidx, 0, SWT.RIGHT);
		fd_lblCount.left = new FormAttachment(0);
		fd_lblCount.bottom = new FormAttachment(0, 56);
		fd_lblCount.top = new FormAttachment(0, 40);
		lblCount.setLayoutData(fd_lblCount);
		lblCount.setText(Messages.SavePointPart_count);

		txtCount = new Text(parent, SWT.BORDER);
		FormData fd_txtCount = new FormData();
		fd_txtCount.top = new FormAttachment(txtChecksum, 9);
		fd_txtCount.right = new FormAttachment(100, -10);
		fd_txtCount.left = new FormAttachment(0, 98);
		txtCount.setLayoutData(fd_txtCount);
		txtCount.setBackground(SWTResourceManager.getColor(SWT.COLOR_WHITE));
		txtCount.setEditable(false);

		Label lblFileNo = new Label(parent, SWT.NONE);
		lblFileNo.setAlignment(SWT.RIGHT);
		FormData fd_lblFileNo = new FormData();
		fd_lblFileNo.right = new FormAttachment(lblFliidx, 0, SWT.RIGHT);
		fd_lblFileNo.left = new FormAttachment(0);
		fd_lblFileNo.bottom = new FormAttachment(0, 93);
		fd_lblFileNo.top = new FormAttachment(0, 74);
		lblFileNo.setLayoutData(fd_lblFileNo);
		lblFileNo.setText(Messages.SavePointPart_fileNo);

		txtFileNo = new Text(parent, SWT.BORDER);
		FormData fd_txtFileNo = new FormData();
		fd_txtFileNo.left = new FormAttachment(txtChecksum, 0, SWT.LEFT);
		fd_txtFileNo.top = new FormAttachment(txtCount, 15);
		fd_txtFileNo.right = new FormAttachment(100, -10);
		txtFileNo.setLayoutData(fd_txtFileNo);
		txtFileNo.setBackground(SWTResourceManager.getColor(SWT.COLOR_WHITE));
		txtFileNo.setEditable(false);

		Label lblUpdateTime = new Label(parent, SWT.NONE);
		lblUpdateTime.setAlignment(SWT.RIGHT);
		FormData fd_lblUpdateTime = new FormData();
		fd_lblUpdateTime.top = new FormAttachment(lblFileNo, 13);
		fd_lblUpdateTime.right = new FormAttachment(lblFliidx, 0, SWT.RIGHT);
		fd_lblUpdateTime.left = new FormAttachment(0);
		lblUpdateTime.setLayoutData(fd_lblUpdateTime);
		lblUpdateTime.setText(Messages.SavePointPart_updateTime);

		txtUpdateTime = new Text(parent, SWT.BORDER);
		fd_lblUpdateTime.bottom = new FormAttachment(txtUpdateTime, 0, SWT.BOTTOM);
		FormData fd_txtUpdateTime = new FormData();
		fd_txtUpdateTime.left = new FormAttachment(txtChecksum, 0, SWT.LEFT);
		fd_txtUpdateTime.top = new FormAttachment(txtFileNo, 13);
		fd_txtUpdateTime.right = new FormAttachment(100, -10);
		txtUpdateTime.setLayoutData(fd_txtUpdateTime);
		txtUpdateTime.setBackground(SWTResourceManager.getColor(SWT.COLOR_WHITE));
		txtUpdateTime.setEditable(false);

		log.info(this.getClass().getSimpleName() + " @PostConstruct method called."); //$NON-NLS-1$

//		initFormData();
	}

	@Inject
	@Optional
	void onClientBizMetaCreated(final @UIEventTopic(Pi2Events.CLIENT_BIZ_META_CREATED_SAVEPOINT) CmdEnum cmdEnum) {
		// do load data
		initFormData();
		eventBroker.post(Pi2Events.OPERATION, OpEnum.client_biz_meta_loaded.getDisplayText());
	}
	
	@Inject
	@Optional
	void onServerStart(final @UIEventTopic(Pi2Events.SERVER_STARTUP_SAVEPOINT) CmdEnum cmdEnum) {
		// TODO update UI state
		if (CmdEnum.startup.equals(cmdEnum)) {
			// TODO load initial data
			if (UIConst.RUN_AS_SERVER.equals(Pi2ContextUtil.getRunAs())) {
				initFormData();
				// update operation displayText
				// should be: s3_update_ui_savepoint_after_startup
				eventBroker.post(Pi2Events.OPERATION, OpEnum.s3_update_ui_after_startup.getDisplayText());
			}
			if (UIConst.RUN_AS_CLIENT.equals(Pi2ContextUtil.getRunAs())) {

				// case 1: runMode = NEW/RERUN the very first time run server, there is no
				// savepoint file, set notice
				if (RunModeEnum.NEW.equals(Pi2ContextUtil.getRunMode())) {
					// TODO set Message label info:
					// after client connected, server will generate/re-generate save-point file, and
					// will be loaded.
				}

				// case 2: RERUN RunModeEnum, load exist save-point info
				if (RunModeEnum.RERUN.equals(Pi2ContextUtil.getRunMode())) {
					initFormData();
					// update operation displayText
					// should be: s3_update_ui_savepoint_after_startup
					eventBroker.post(Pi2Events.OPERATION, OpEnum.s3_update_ui_after_startup.getDisplayText());
				}
			}
		}

	}
	
	@Inject
	@Optional
	void onClientStart(final @UIEventTopic(Pi2Events.CLIENT_STARTUP_SAVEPOINT) CmdEnum cmdEnum) {
		// case 1: runMode = NEW/RERUN the very first time run server, there is no
		// savepoint file, set notice
		if (RunModeEnum.NEW.equals(Pi2ContextUtil.getRunMode())) {
			// TODO set Message label info:
			// after client connected, server will generate/re-generate save-point file, and
			// will be loaded.
		}

		// case 2: RERUN RunModeEnum, load exist save-point info
		if (RunModeEnum.RERUN.equals(Pi2ContextUtil.getRunMode())) {
			initFormData();
			// update operation displayText
			// should be: s3_update_ui_savepoint_after_startup
			eventBroker.post(Pi2Events.OPERATION, OpEnum.s3_update_ui_after_startup.getDisplayText());
		}
	}

	private void initFormData() {
		Savepoint sp = savepointService.load();
		if (sp == null) return;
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
