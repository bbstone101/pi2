package cn.bbstone.pisces2.ui.base.notify;

import java.util.ArrayList;
import java.util.List;

import org.eclipse.e4.core.services.events.IEventBroker;
import org.osgi.service.component.annotations.Component;

import cn.bbstone.pisces2.listener.IListenerRegister;
import cn.bbstone.pisces2.listener.OpEnum;
import cn.bbstone.pisces2.listener.OpUtil;
import cn.bbstone.pisces2.ui.base.enums.CmdEnum;
import cn.bbstone.pisces2.ui.views.statusbar.PresenceEnum;

@Component
public class Pi2ListenerRegister implements IListenerRegister {

	private IEventBroker eventBroker;
	private List<OpEnum> filter = new ArrayList<>();

	@Override
	public void register() {

		OpUtil.addListener(OpEnum.s4_done_startup_server, opEvent -> {
			// --------------------------------------- notify status bar update after
			// startup success
			// update operation displayText
			eventBroker.post(Pi2Events.OPERATION, OpEnum.s4_done_startup_server.getDisplayText());
			// update presence icon & text
			eventBroker.post(Pi2Events.PRESENCE, PresenceEnum.online);
			// --------------------------------------- notify UI update after startup
			// success
			// notify save-point part
			eventBroker.post(Pi2Events.SERVER_STARTUP_SAVEPOINT, CmdEnum.startup);
			// notify file list part
			eventBroker.post(Pi2Events.SERVER_STARTUP_FILELIST, CmdEnum.startup);
			// notify connection information part
			eventBroker.post(Pi2Events.SERVER_STARTUP_CONNINFO, CmdEnum.startup);
			// notify startup command handler
			eventBroker.post(Pi2Events.SERVER_STARTUP_HANDLER, CmdEnum.startup);

			//

		});
		filter.add(OpEnum.s4_done_startup_server);

		OpUtil.addListener(OpEnum.s99_server_shutdown, opEvent -> {
			// --------------------------------------- notify status bar update after
			// startup success
			// update operation displayText
			eventBroker.post(Pi2Events.OPERATION, OpEnum.s99_server_shutdown.getDisplayText());
			// update presence icon & text
			eventBroker.post(Pi2Events.PRESENCE, PresenceEnum.offline);
			// --------------------------------------- notify UI update after startup
			// success
//			// notify save-point part
//			eventBroker.post(Pi2Events.SERVER_STARTUP_SAVEPOINT, CmdEnum.stop);
//			// notify file list part
//			eventBroker.post(Pi2Events.SERVER_STARTUP_FILELIST, CmdEnum.stop);
//			// notify connection information part
//			eventBroker.post(Pi2Events.SERVER_STARTUP_CONNINFO, CmdEnum.stop);
//			// notify startup command handler
//			eventBroker.post(Pi2Events.SERVER_STARTUP_HANDLER, CmdEnum.stop);

			//

		});
		filter.add(OpEnum.s99_server_shutdown);

		OpUtil.addListener(OpEnum.client_biz_meta_created, opEvent -> {
			// update operation displayText
			eventBroker.post(Pi2Events.OPERATION, OpEnum.client_biz_meta_created.getDisplayText());

			// notify save-point part
			eventBroker.post(Pi2Events.CLIENT_BIZ_META_CREATED_SAVEPOINT, CmdEnum.NA);
			
			// notify file list part
			eventBroker.post(Pi2Events.CLIENT_BIZ_META_CREATED_FILELIST, CmdEnum.NA);

		});
		filter.add(OpEnum.client_biz_meta_created);

		for (OpEnum opEnum : OpEnum.values()) {
			if (filter.contains(opEnum))
				continue;
//			if (OpEnum.s4_done_startup_server.equals(opEnum)) continue;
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
