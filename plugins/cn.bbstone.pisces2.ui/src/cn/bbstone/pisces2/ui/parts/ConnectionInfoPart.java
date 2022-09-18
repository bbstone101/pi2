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
		lblServerHost.setAlignment(SWT.RIGHT);
		FormData fd_lblServerHost = new FormData();
		fd_lblServerHost.left = new FormAttachment(0);
		lblServerHost.setLayoutData(fd_lblServerHost);
		lblServerHost.setText("服务器主机：");
		
		Label lblServerPort = new Label(parent, SWT.NONE);
		fd_lblServerHost.top = new FormAttachment(lblServerPort, 23);
		lblServerPort.setAlignment(SWT.RIGHT);
		FormData fd_lblServerPort = new FormData();
		fd_lblServerPort.top = new FormAttachment(0, 26);
		fd_lblServerPort.left = new FormAttachment(0);
		lblServerPort.setLayoutData(fd_lblServerPort);
		lblServerPort.setText("服务器端口：");
		
		txtServerPort = new Text(parent, SWT.BORDER);
		fd_lblServerPort.bottom = new FormAttachment(txtServerPort, 0, SWT.BOTTOM);
		fd_lblServerPort.right = new FormAttachment(txtServerPort, -16);
		FormData fd_txtServerPort = new FormData();
		fd_txtServerPort.left = new FormAttachment(0, 97);
		fd_txtServerPort.right = new FormAttachment(100, -5);
		fd_txtServerPort.top = new FormAttachment(0, 24);
		txtServerPort.setLayoutData(fd_txtServerPort);
		
		txtServerHost = new Text(parent, SWT.BORDER);
		fd_lblServerHost.bottom = new FormAttachment(txtServerHost, 0, SWT.BOTTOM);
		fd_lblServerHost.right = new FormAttachment(txtServerHost, -16);
		FormData fd_txtServerHost = new FormData();
		fd_txtServerHost.left = new FormAttachment(0, 97);
		fd_txtServerHost.right = new FormAttachment(100, -5);
		fd_txtServerHost.top = new FormAttachment(txtServerPort, 21);
		txtServerHost.setLayoutData(fd_txtServerHost);
		
		Label lblConnClients = new Label(parent, SWT.NONE);
		lblConnClients.setAlignment(SWT.RIGHT);
		FormData fd_lblConnClients = new FormData();
		fd_lblConnClients.bottom = new FormAttachment(lblServerHost, 44, SWT.BOTTOM);
		fd_lblConnClients.top = new FormAttachment(lblServerHost, 25);
		fd_lblConnClients.left = new FormAttachment(0);
		fd_lblConnClients.right = new FormAttachment(0, 81);
		lblConnClients.setLayoutData(fd_lblConnClients);
		lblConnClients.setText("连接客户端：");
		
		List listConnClients = new List(parent, SWT.BORDER);
		FormData fd_listConnClients = new FormData();
		fd_listConnClients.left = new FormAttachment(lblConnClients, 16);
		fd_listConnClients.right = new FormAttachment(100, -5);
		fd_listConnClients.top = new FormAttachment(txtServerHost, 25);
		fd_listConnClients.bottom = new FormAttachment(100, -10);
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
