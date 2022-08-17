 
package cn.bbstone.pisces2.ui.handlers;

import javax.inject.Inject;

import org.eclipse.e4.core.di.annotations.Execute;

import cn.bbstone.pisces2.model.LogsService;

public class TestLogHandler {
	
	@Inject
	private LogsService logsService;
	
	@Execute
	public void execute() {
		System.out.println("test log command called.");
//		log.info((this.getClass().getSimpleName() + " called"));
		logsService.printLog(null);;
	}
		
}