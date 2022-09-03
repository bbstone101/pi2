package cn.bbstone.pisces2.ui.handlers;

import javax.inject.Named;

import org.eclipse.e4.core.di.annotations.CanExecute;
import org.eclipse.e4.core.di.annotations.Execute;
import org.eclipse.e4.ui.services.IServiceConstants;
import org.eclipse.e4.ui.workbench.IWorkbench;
import org.eclipse.jface.dialogs.MessageDialog;
import org.eclipse.swt.widgets.Shell;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import cn.bbstone.pisces2.ui.base.Pi2ContextUtil;

public class ExitHandler {
	private static Logger log = LoggerFactory.getLogger(ExitHandler.class);
	
	@CanExecute
	public boolean canExecute() {
		return true;
	}
	
	@Execute
	public void execute(IWorkbench workbench,  @Named (IServiceConstants.ACTIVE_SHELL)Shell shell) {
//		System.out.println((this.getClass().getSimpleName() + " called"));
		log.info((this.getClass().getSimpleName() + " called"));
		if (Pi2ContextUtil.isRunning()) {
			if (MessageDialog.openConfirm(shell, "Confirmation",
					"Do you want to exit?")) {
				workbench.close();
			}
		} else {
			workbench.close();
		}
	}
	
}
