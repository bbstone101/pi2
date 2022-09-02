package cn.bbstone.pisces2.ui.parts;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.inject.Inject;

import org.eclipse.e4.core.services.events.IEventBroker;
import org.eclipse.e4.ui.di.Focus;
import org.eclipse.swt.widgets.Composite;

import cn.bbstone.pisces2.ui.base.Pi2Events;
import cn.bbstone.pisces2.ui.views.statusbar.ConnectionEnum;
import cn.bbstone.pisces2.ui.views.statusbar.OperationEnum;
import cn.bbstone.pisces2.ui.views.statusbar.PresenceEnum;
import cn.bbstone.pisces2.ui.views.statusbar.SecurityEnum;

public class ConnectionInfoPart {
//	private static Logger log = LoggerFactory.getLogger(ConnectionInfoPart.class);
	
	@Inject
	IEventBroker eventBroker;
	
	
	@PostConstruct
	public void createControls(Composite parent) {
		// presenceItem
		eventBroker.post(Pi2Events.PRESENCE, PresenceEnum.offline);
		// connectionItem
		eventBroker.post(Pi2Events.CONNECTION, ConnectionEnum.disconnected);
		// operationItem
		eventBroker.post(Pi2Events.OPERATION, OperationEnum.s1_initial.getDisplayText());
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
