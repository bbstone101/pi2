package cn.bbstone.pisces2.ui.handlers;

import javax.inject.Inject;
import javax.inject.Named;

import org.eclipse.e4.core.di.annotations.CanExecute;
import org.eclipse.e4.core.di.annotations.Execute;
import org.eclipse.e4.core.services.events.IEventBroker;
import org.eclipse.e4.ui.services.IServiceConstants;
import org.eclipse.e4.ui.workbench.IWorkbench;
import org.eclipse.jface.dialogs.MessageDialog;
import org.eclipse.swt.widgets.Shell;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import cn.bbstone.e4.ui.log.service.LogsService;
import cn.bbstone.pisces2.client.ClientStarter;
import cn.bbstone.pisces2.cmm.Pi2ContextUtil;
import cn.bbstone.pisces2.cmm.UIConst;
import cn.bbstone.pisces2.listener.OpEnum;
import cn.bbstone.pisces2.server.ServerStarter;
import cn.bbstone.pisces2.ui.base.enums.DialogInfoEnum;
import cn.bbstone.pisces2.ui.base.notify.Pi2Events;
import cn.bbstone.pisces2.ui.job.JobService;

public class ShutdownHandler {
	private static Logger log = LoggerFactory.getLogger(ShutdownHandler.class);

	@Inject
	IEventBroker eventBroker;

	@Inject
	private JobService jobService;
	
	@Inject
	private LogsService logsService;

	@CanExecute
	public boolean canExecute() {
		return true;
	}

	@Execute
	public void execute(IWorkbench workbench, @Named(IServiceConstants.ACTIVE_SHELL) Shell shell) {
//		System.out.println((this.getClass().getSimpleName() + " called"));
		log.info((this.getClass().getSimpleName() + " called"));

		String runAs = Pi2ContextUtil.getRunAs();
		if (runAs == null || runAs.length() == 0) {
			log.error("cannot shutdown, unkonwn error.");
		}
		// runAs server
		if (UIConst.RUN_AS_SERVER.equals(Pi2ContextUtil.getRunAs())) {
			if (Pi2ContextUtil.isRunning()) {
				// shutdown with user confirmation
				if (Pi2ContextUtil.isAnyClientConnected()) {
					if (MessageDialog.openConfirm(shell, DialogInfoEnum.D10004.getTitle(),
							DialogInfoEnum.D10004.getMessage())) {
						doShutdownServer();
					}
				} else {
					if (MessageDialog.openConfirm(shell, DialogInfoEnum.D10003.getTitle(),
							DialogInfoEnum.D10003.getMessage())) {
						doShutdownServer();
					}
				}
			} else {
				MessageDialog.openConfirm(shell, DialogInfoEnum.D10006.getTitle(), DialogInfoEnum.D10006.getMessage());

			}
		}
		// runAs client
		if (UIConst.RUN_AS_CLIENT.equals(Pi2ContextUtil.getRunAs())) {
			if (Pi2ContextUtil.isRunning()) {
				if (MessageDialog.openConfirm(shell, DialogInfoEnum.D10005.getTitle(),
						DialogInfoEnum.D10005.getMessage())) {
					doShutdownClient();
				}
			} else {
				MessageDialog.openConfirm(shell, DialogInfoEnum.D10007.getTitle(), DialogInfoEnum.D10007.getMessage());
			}
		}
	}

	public void doShutdownServer() {
		ServerStarter.shutdown();
		Pi2ContextUtil.setRunning(false);
		eventBroker.post(Pi2Events.OPERATION, OpEnum.s101_server_shutdown.getDisplayText());
		Pi2ContextUtil.reset();
		jobService.cancelJobs();
		
		logsService.dispose();
	}
	
	public void doShutdownClient() {
		ClientStarter.shutdown();
		Pi2ContextUtil.setRunning(false);
		eventBroker.post(Pi2Events.OPERATION, OpEnum.s101_client_shutdown.getDisplayText());
		Pi2ContextUtil.reset();
		jobService.cancelJobs();
		
		logsService.dispose();
	}

}
