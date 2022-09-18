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
	private Text txtServerPort;
	private Text txtServerHost;
	
	
	@PostConstruct
	public void createControls(Composite parent) {
		parent.setLayout(new FormLayout());
		
		Label lblServerHost = new Label(parent, SWT.NONE);
		FormData fd_lblServerHost = new FormData();
		fd_lblServerHost.left = new FormAttachment(100, -442);
		lblServerHost.setLayoutData(fd_lblServerHost);
		lblServerHost.setText("服务器主机：");
		
		Label lblServerPort = new Label(parent, SWT.NONE);
		FormData fd_lblServerPort = new FormData();
		fd_lblServerPort.left = new FormAttachment(0, 7);
		lblServerPort.setLayoutData(fd_lblServerPort);
		lblServerPort.setText("服务器端口：");
		
		txtServerPort = new Text(parent, SWT.BORDER);
		fd_lblServerPort.right = new FormAttachment(txtServerPort, -12);
		fd_lblServerPort.top = new FormAttachment(txtServerPort, 2, SWT.TOP);
		FormData fd_txtServerPort = new FormData();
		fd_txtServerPort.top = new FormAttachment(0, 24);
		fd_txtServerPort.right = new FormAttachment(100, -10);
		fd_txtServerPort.left = new FormAttachment(0, 84);
		txtServerPort.setLayoutData(fd_txtServerPort);
		
		txtServerHost = new Text(parent, SWT.BORDER);
		fd_lblServerHost.top = new FormAttachment(txtServerHost, 2, SWT.TOP);
		fd_lblServerHost.right = new FormAttachment(100, -377);
		FormData fd_txtServerHost = new FormData();
		fd_txtServerHost.top = new FormAttachment(txtServerPort, 21);
		fd_txtServerHost.right = new FormAttachment(txtServerPort, 0, SWT.RIGHT);
		fd_txtServerHost.left = new FormAttachment(0, 84);
		txtServerHost.setLayoutData(fd_txtServerHost);
		
		Label lblConnClients = new Label(parent, SWT.NONE);
		FormData fd_lblConnClients = new FormData();
		lblConnClients.setLayoutData(fd_lblConnClients);
		lblConnClients.setText("连接客户端：");
		
		List listConnClients = new List(parent, SWT.BORDER);
		fd_lblConnClients.right = new FormAttachment(listConnClients, -11);
		fd_lblConnClients.left = new FormAttachment(listConnClients, -76, SWT.LEFT);
		fd_lblConnClients.top = new FormAttachment(listConnClients, 3, SWT.TOP);
		FormData fd_listConnClients = new FormData();
		fd_listConnClients.bottom = new FormAttachment(100, -35);
		fd_listConnClients.top = new FormAttachment(txtServerHost, 25);
		fd_listConnClients.right = new FormAttachment(txtServerPort, 0, SWT.RIGHT);
		fd_listConnClients.left = new FormAttachment(txtServerPort, 0, SWT.LEFT);
		listConnClients.setLayoutData(fd_listConnClients);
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
