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

import cn.bbstone.pisces2.listener.IListenerRegister;
import cn.bbstone.pisces2.server.FileServer;
import cn.bbstone.pisces2.ui.base.Pi2ContextUtil;
import cn.bbstone.pisces2.ui.base.Pi2Events;
import cn.bbstone.pisces2.ui.base.Pi2ListenerRegister;
import cn.bbstone.pisces2.ui.base.RunMode;
import cn.bbstone.pisces2.ui.base.UIConst;
import cn.bbstone.pisces2.ui.job.JobService;
import cn.bbstone.pisces2.ui.views.statusbar.OperationEnum;

public class StartupHandler {

	private static Logger log = LoggerFactory.getLogger(StartupHandler.class);

	@Inject
	IEventBroker eventBroker;

	@Inject
	IListenerRegister listenerRegister;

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

		// set eventBroker
		((Pi2ListenerRegister) listenerRegister).setEventBroker(eventBroker);

		if (UIConst.RUN_AS_SERVER.equals(Pi2ContextUtil.getRunAs())) {
			eventBroker.post(Pi2Events.OPERATION, OperationEnum.s2_loading_server.getDisplayText());
		} else {
			eventBroker.post(Pi2Events.OPERATION, OperationEnum.s2_loading_client.getDisplayText());
		}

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
			jobService.newJob(sync, "startup-new", () -> {
				log.info("server starting...");
				FileServer.startup(listenerRegister); // will block thread
			}, () -> { // will never run this because thread blocked by FileServer.startup() method
				// TODO job will not run here... why?

				log.info("enable/disable UI menu/buttons, update status, etc.");
				// enable/disable UI menu/buttons, update status, etc.

			});
			// if server startup successfully, update statusbar operation msg
//			eventBroker.post(Events.OPERATION, OperationEnum.s4_done_startup_server.getDisplayText());
			break;
		case CONTINUE:
			if (MessageDialog.openConfirm(shell, "Confirmation", "Pi2上次启动运行未完全结束，是否接着上次运行的位置继续执行？")) {
				jobService.newJob(sync, "startup-continue", () -> {
					FileServer.startup(listenerRegister);
				}, () -> {
					// enable/disable UI menu/buttons, update status, etc.
				});
			}
			break;
		case RERUN:
			if (MessageDialog.openConfirm(shell, "请确认", "Do you want to exit?")) {
				jobService.newJob(sync, "startup-rerun", () -> {
					FileServer.startup(listenerRegister);
				}, () -> {
					// enable/disable UI menu/buttons, update status, etc.
				});
			}
			break;
		default:

		}
	}

	
	private RunMode startMode() {
		RunMode runMode = RunMode.CONTINUE;
//		RunMode runMode = RunMode.NEW;
//		boolean spExists = Files.exists(Paths.get(FLIUtil.getServerSpPathStr()));
//		boolean idxExists = Files.exists(Paths.get(FLIUtil.getServerIdxPathStr()));
//		if (spExists && idxExists) { //run before
//			FliSavePoint sp = FLIUtil.readServerSavePoint();
//			if (sp.getFileNo() > 0 && sp.getCount() == sp.getFileNo()) {
//				runMode = RunMode.RERUN;
//			} else {
//				runMode = RunMode.CONTINUE;
//			}
//		}
		Pi2ContextUtil.setRunMode(runMode);
		return runMode;
	}


}
