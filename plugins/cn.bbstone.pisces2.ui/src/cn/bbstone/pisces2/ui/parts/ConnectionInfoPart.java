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
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.layout.GridData;

public class ConnectionInfoPart {
//	private static Logger log = LoggerFactory.getLogger(ConnectionInfoPart.class);
	
	@Inject
	IEventBroker eventBroker;
	private Text txtServerPort;
	private Text txtServerHost;
	
	
	@PostConstruct
	public void createControls(Composite parent) {
		parent.setLayout(new GridLayout(2, false));
		
		Label lblServerPort = new Label(parent, SWT.NONE);
		lblServerPort.setAlignment(SWT.RIGHT);
		lblServerPort.setText("服务器端口：");
		
		txtServerPort = new Text(parent, SWT.BORDER);
		GridData gd_txtServerPort = new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1);
		gd_txtServerPort.widthHint = 257;
		txtServerPort.setLayoutData(gd_txtServerPort);
		
		Label lblServerHost = new Label(parent, SWT.NONE);
		lblServerHost.setAlignment(SWT.RIGHT);
		lblServerHost.setText("服务器主机：");
		
		txtServerHost = new Text(parent, SWT.BORDER);
		GridData gd_txtServerHost = new GridData(SWT.FILL, SWT.CENTER, false, false, 1, 1);
		gd_txtServerHost.widthHint = 248;
		txtServerHost.setLayoutData(gd_txtServerHost);
		
		Label lblConnClients = new Label(parent, SWT.NONE);
		lblConnClients.setLayoutData(new GridData(SWT.LEFT, SWT.TOP, false, false, 1, 1));
		lblConnClients.setAlignment(SWT.RIGHT);
		lblConnClients.setText("连接客户端：");
		
		List listConnClients = new List(parent, SWT.BORDER);
		GridData gd_listConnClients = new GridData(SWT.FILL, SWT.CENTER, false, false, 1, 1);
		gd_listConnClients.widthHint = 252;
		gd_listConnClients.heightHint = 174;
		listConnClients.setLayoutData(gd_listConnClients);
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
