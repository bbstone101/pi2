package cn.bbstone.pisces2.ui.parts;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.inject.Inject;

import org.eclipse.e4.core.services.events.IEventBroker;
import org.eclipse.e4.ui.di.Focus;
import org.eclipse.swt.widgets.Composite;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import cn.bbstone.pisces2.ui.views.StatusBarView.Events;
import cn.bbstone.pisces2.ui.views.statusbar.ConnectionEnum;
import cn.bbstone.pisces2.ui.views.statusbar.OperationEnum;
import cn.bbstone.pisces2.ui.views.statusbar.PresenceEnum;
import cn.bbstone.pisces2.ui.views.statusbar.SecurityEnum;

public class ConnectionInfoPart {
	private static Logger log = LoggerFactory.getLogger(ConnectionInfoPart.class);
	
	@Inject
	IEventBroker eventBroker;
	
	
	@PostConstruct
	public void createControls(Composite parent) {
		// presenceItem
		eventBroker.post(Events.PRESENCE, PresenceEnum.offline);
		// connectionItem
		eventBroker.post(Events.CONNECTION, ConnectionEnum.disconnected);
		// operationItem
		eventBroker.post(Events.OPERATION, OperationEnum.s1_initial.getDisplayText());
		// securityItem
		eventBroker.post(Events.SECURITY, SecurityEnum.unsecure);
		
		
	}
	
	@Focus
	public void setFocus() {
//		text.setFocus();
	}

	@PreDestroy
	public void dispose() {
		
	}
	
}
