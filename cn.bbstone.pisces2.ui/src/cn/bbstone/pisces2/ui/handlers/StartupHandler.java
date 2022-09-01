package cn.bbstone.pisces2.ui.handlers;

import javax.inject.Inject;
import javax.inject.Named;

import org.eclipse.e4.core.di.annotations.CanExecute;
import org.eclipse.e4.core.di.annotations.Execute;
import org.eclipse.e4.core.services.events.IEventBroker;
import org.eclipse.e4.ui.di.UISynchronize;
import org.eclipse.e4.ui.services.IServiceConstants;
import org.eclipse.e4.ui.workbench.IWorkbench;
import org.eclipse.jface.dialogs.MessageDialog;
import org.eclipse.swt.widgets.Shell;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import cn.bbstone.pisces2.server.FileServer;
import cn.bbstone.pisces2.ui.job.JobService;
import cn.bbstone.pisces2.ui.views.StatusBarView.Events;
import cn.bbstone.pisces2.ui.views.statusbar.OperationEnum;

public class StartupHandler {
	
	private static Logger log = LoggerFactory.getLogger(StartupHandler.class);
	
	@Inject
	IEventBroker eventBroker;
	
	@Inject
	private UISynchronize sync;
	
	@Inject
	private JobService jobService;

	@CanExecute
	public boolean canExecute() {
		return true;
	}

	@Execute
	public void execute(IWorkbench workbench, @Named(IServiceConstants.ACTIVE_SHELL) Shell shell) {
//		System.out.println((this.getClass().getSimpleName() + " called"));
		log.info((this.getClass().getSimpleName() + " called"));

		// TODO check config setting run as server or client
		eventBroker.post(Events.OPERATION, OperationEnum.s2_loading_server.getDisplayText());
//		eventBroker.post(Events.OPERATION, OperationEnum.s2_loading_client.getDisplayText());
		
		// check if savepoint file & fli.idx file exists

		// if exists(sp & idx)

		// if run complete
		// show MessageDialog, whether want to run it again?
		// if true, start server to run
		// if false, close dialog, update status bar

		// if not complete,
		// show dialog, display current progress, whether continue?
		// if true, start server continue running
		// if false, close dialog, update status bar

		// if non-exists(sp & idx)
		// start server to run, and update status bar
		switch (startMode()) {
		case NEW:
			// TODO startup server in another thread, or will be block
			jobService.newJob(sync, "start server/client", () -> {
				FileServer.startup();
				log.info("server starting...");
			}, ()-> {
				// TODO job will not run here... why?
				
				log.info("enable/disable UI menu/buttons, update status, etc.");
				// enable/disable UI menu/buttons, update status, etc.
				
				
			});
			// if server startup successfully, update statusbar operation msg
//			eventBroker.post(Events.OPERATION, OperationEnum.s4_done_startup_server.getDisplayText());
			break;
		case CONTINUE:
			if (MessageDialog.openConfirm(shell, "Confirmation", "Do you want to exit?")) {
				jobService.newJob(sync, "start server/client", () -> {
					FileServer.startup();
				}, ()-> {
					// enable/disable UI menu/buttons, update status, etc.
				});
			}
			break;
		case RERUN:
			if (MessageDialog.openConfirm(shell, "请确认", "Do you want to exit?")) {
				jobService.newJob(sync, "start server/client", ()-> {
					FileServer.startup();
				}, ()-> {
					// enable/disable UI menu/buttons, update status, etc.
				});
			}
			break;
		default:

		}
	}

	private RunMode startMode() {
//		boolean spExists = Files.exists(Paths.get(FLIUtil.getServerSpPathStr()));
//		boolean idxExists = Files.exists(Paths.get(FLIUtil.getServerIdxPathStr()));
//		if (spExists && idxExists) { //run before
//			FliSavePoint sp = FLIUtil.readServerSavePoint();
//			if (sp.getFileNo() > 0 && sp.getCount() == sp.getFileNo()) {
//				return RunMode.RERUN;
//			} else {
//				return RunMode.CONTINUE;
//			}
//		}
		return RunMode.NEW;
	}

	private static enum RunMode {
		NEW, CONTINUE, RERUN;
	}

}
