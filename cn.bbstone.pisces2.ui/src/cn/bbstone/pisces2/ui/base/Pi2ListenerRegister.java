package cn.bbstone.pisces2.ui.base;

import org.eclipse.e4.core.services.events.IEventBroker;
import org.osgi.service.component.annotations.Component;

import cn.bbstone.pisces2.listener.IListenerRegister;
import cn.bbstone.pisces2.listener.OpEnum;
import cn.bbstone.pisces2.listener.OpUtil;
import cn.bbstone.pisces2.ui.views.statusbar.PresenceEnum;

@Component
public class Pi2ListenerRegister implements IListenerRegister {

	private IEventBroker eventBroker;

	@Override
	public void register() {
		
		OpUtil.addListener(OpEnum.s4_done_startup_server, opEvent -> {
			// --------------------------------------- notify status bar update after startup success
			// update operation displayText
			eventBroker.post(Pi2Events.OPERATION, OpEnum.s4_done_startup_server.getDisplayText());
			// update presence icon & text
			eventBroker.post(Pi2Events.PRESENCE, PresenceEnum.online);
			// --------------------------------------- notify UI update after startup success
			// notify save-point part to update UI
			eventBroker.post(Pi2Events.STARTUP_SAVEPOINT, CmdEnum.startup);
			// notify save-point part to update UI
			eventBroker.post(Pi2Events.STARTUP_FILELIST, CmdEnum.startup);
			// notify save-point part to update UI
			eventBroker.post(Pi2Events.STARTUP_CONNINFO, CmdEnum.startup);
			
			// 
			
		});
		
		for (OpEnum opEnum : OpEnum.values()) {
			if (OpEnum.s4_done_startup_server.equals(opEnum)) continue;
			OpUtil.addListener(opEnum, opEvent -> {
				eventBroker.post(Pi2Events.OPERATION, opEnum.getDisplayText());
//                        log.info("opMsg: {}", opEvent.getOp().getDisplayText());
			});
		}
	}

	public void setEventBroker(IEventBroker eventBroker) {
		this.eventBroker = eventBroker;
	}
	
	

}
