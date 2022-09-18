package cn.bbstone.pisces2.ui.parts;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.inject.Inject;

import org.eclipse.e4.core.services.events.IEventBroker;
import org.eclipse.e4.ui.di.Focus;
import org.eclipse.swt.widgets.Composite;

import cn.bbstone.pisces2.listener.OpEnum;
import cn.bbstone.pisces2.ui.base.notify.Pi2Events;
import cn.bbstone.pisces2.ui.views.statusbar.ConnectionEnum;
import cn.bbstone.pisces2.ui.views.statusbar.PresenceEnum;
import cn.bbstone.pisces2.ui.views.statusbar.SecurityEnum;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.SWT;
import org.eclipse.swt.layout.RowLayout;
import org.eclipse.swt.widgets.Text;
import org.eclipse.swt.layout.RowData;
import org.eclipse.swt.layout.FormLayout;
import org.eclipse.swt.layout.FormData;
import org.eclipse.swt.layout.FormAttachment;
import org.eclipse.swt.widgets.List;

public class ConnectionInfoPart {
//	private static Logger log = LoggerFactory.getLogger(ConnectionInfoPart.class);
	
	@Inject
	IEventBroker eventBroker;
	private Text text;
	private Text text_1;
	
	
	@PostConstruct
	public void createControls(Composite parent) {
		parent.setLayout(new FormLayout());
		
		Label lblNewLabel_1 = new Label(parent, SWT.NONE);
		FormData fd_lblNewLabel_1 = new FormData();
		lblNewLabel_1.setLayoutData(fd_lblNewLabel_1);
		lblNewLabel_1.setText("服务器主机：");
		
		Label lblNewLabel = new Label(parent, SWT.NONE);
		FormData fd_lblNewLabel = new FormData();
		fd_lblNewLabel.right = new FormAttachment(lblNewLabel_1, 0, SWT.RIGHT);
		lblNewLabel.setLayoutData(fd_lblNewLabel);
		lblNewLabel.setText("服务器端口：");
		
		text = new Text(parent, SWT.BORDER);
		fd_lblNewLabel.top = new FormAttachment(text, 2, SWT.TOP);
		FormData fd_text = new FormData();
		fd_text.top = new FormAttachment(0, 24);
		fd_text.right = new FormAttachment(100, -10);
		fd_text.left = new FormAttachment(0, 84);
		text.setLayoutData(fd_text);
		
		text_1 = new Text(parent, SWT.BORDER);
		fd_lblNewLabel_1.top = new FormAttachment(text_1, 2, SWT.TOP);
		fd_lblNewLabel_1.right = new FormAttachment(100, -370);
		FormData fd_text_1 = new FormData();
		fd_text_1.top = new FormAttachment(text, 21);
		fd_text_1.right = new FormAttachment(text, 0, SWT.RIGHT);
		fd_text_1.left = new FormAttachment(0, 84);
		text_1.setLayoutData(fd_text_1);
		
		Label label = new Label(parent, SWT.NONE);
		FormData fd_label = new FormData();
		label.setLayoutData(fd_label);
		label.setText("连接客户端：");
		
		List list = new List(parent, SWT.BORDER);
		fd_label.top = new FormAttachment(list, 3, SWT.TOP);
		fd_label.right = new FormAttachment(list, -4);
		FormData fd_list = new FormData();
		fd_list.bottom = new FormAttachment(100, -35);
		fd_list.top = new FormAttachment(text_1, 25);
		fd_list.right = new FormAttachment(text, 0, SWT.RIGHT);
		fd_list.left = new FormAttachment(text, 0, SWT.LEFT);
		list.setLayoutData(fd_list);
		// presenceItem
		eventBroker.post(Pi2Events.PRESENCE, PresenceEnum.offline);
		// connectionItem
		eventBroker.post(Pi2Events.CONNECTION, ConnectionEnum.disconnected);
		// operationItem
		eventBroker.post(Pi2Events.OPERATION, OpEnum.s1_initial.getDisplayText());
		// securityItem
		eventBroker.post(Pi2Events.SECURITY, SecurityEnum.unsecure);
		
		
	}
	
	@Focus
	public void setFocus() {
//		text.setFocus();
	}

	@PreDestroy
	public void dispose() {
		
	}
}
