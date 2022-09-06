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

public class ExitHandler {
	private static Logger log = LoggerFactory.getLogger(ExitHandler.class);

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
		
		if ( !Pi2ContextUtil.isRunning() ) {
			doClose(workbench, shell);
		}
		
		if (UIConst.RUN_AS_SERVER.equals(Pi2ContextUtil.getRunAs())) {
			if (Pi2ContextUtil.isRunning()) {
				// runAs client
				if (MessageDialog.openConfirm(shell, DialogInfoEnum.D10008.getTitle(),
						DialogInfoEnum.D10008.getMessage())) {
					doCloseServer(workbench, shell);
					
//					Pi2ContextUtil.setRunning(false);
//					eventBroker.post(Pi2Events.OPERATION, OpEnum.s101_server_shutdown.getDisplayText());
//					Pi2ContextUtil.reset();
//					workbench.close();
				}
			} else {
				if (MessageDialog.openConfirm(shell, DialogInfoEnum.D10010.getTitle(),
						DialogInfoEnum.D10010.getMessage())) {
					doCloseServer(workbench, shell);
					
//					Pi2ContextUtil.setRunning(false);
//					eventBroker.post(Pi2Events.OPERATION, OpEnum.s101_server_shutdown.getDisplayText());
//					Pi2ContextUtil.reset();
//					workbench.close();
				}
			}
			// runAs client
			if (UIConst.RUN_AS_CLIENT.equals(Pi2ContextUtil.getRunAs())) {
				if (Pi2ContextUtil.isRunning()) {
					if (MessageDialog.openConfirm(shell, DialogInfoEnum.D10009.getTitle(),
							DialogInfoEnum.D10009.getMessage())) {
						doCloseClient(workbench, shell);
//						Pi2ContextUtil.setRunning(false);
//						eventBroker.post(Pi2Events.OPERATION, OpEnum.s101_client_shutdown.getDisplayText());
//						Pi2ContextUtil.reset();
//						workbench.close();
					}

				} else {
					if (MessageDialog.openConfirm(shell, DialogInfoEnum.D10010.getTitle(),
							DialogInfoEnum.D10010.getMessage())) {
						doCloseClient(workbench, shell);
//						Pi2ContextUtil.setRunning(false);
//						eventBroker.post(Pi2Events.OPERATION, OpEnum.s101_client_shutdown.getDisplayText());
//						Pi2ContextUtil.reset();
//						workbench.close();
					}
				}
			}

		}
	}
	
	private void doClose(IWorkbench workbench, Shell shell) {
		eventBroker.post(Pi2Events.OPERATION, OpEnum.s101_server_shutdown.getDisplayText());
		Pi2ContextUtil.reset();
		jobService.cancelJobs();
		
		logsService.dispose();
		
		shell.close();
		workbench.close();
	}
	
	private void doCloseServer(IWorkbench workbench, Shell shell) {
		ServerStarter.shutdown();
		Pi2ContextUtil.setRunning(false);
		eventBroker.post(Pi2Events.OPERATION, OpEnum.s101_server_shutdown.getDisplayText());
		Pi2ContextUtil.reset();
		jobService.cancelJobs();
		
		logsService.dispose();
		
		shell.close();
		workbench.close();
	}
	private void doCloseClient(IWorkbench workbench, Shell shell) {
		ClientStarter.shutdown();
		Pi2ContextUtil.setRunning(false);
		eventBroker.post(Pi2Events.OPERATION, OpEnum.s101_client_shutdown.getDisplayText());
		Pi2ContextUtil.reset();
		jobService.cancelJobs();
		
		logsService.dispose();
//		EventManager.clos
		shell.close();
		workbench.close();
	}

}
