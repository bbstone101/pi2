package cn.bbstone.e4.ui.service.impl;

import org.osgi.service.component.annotations.Component;

import cn.bbstone.e4.ui.logview.LogsIOConsole;
import cn.bbstone.e4.ui.logview.LogsIOConsoleOutputStream;
import cn.bbstone.e4.ui.service.LogsService;

@Component
public class LogsServiceImpl implements LogsService {

	private LogsIOConsole logsIOConsole;
	
	@Override
	public void setIOConsole(LogsIOConsole logsIOConsole) {
		this.logsIOConsole = logsIOConsole;
	}

	@Override
	public void printLog(String log) {
		LogsIOConsoleOutputStream oputs = logsIOConsole.newOutputStream();
		for (int i = 0; i < 10; i++) {
			try {
//				oputs.write("Hello -> " + i);
				oputs.write("Hello -> " + i + "\r\n");
//				oputs.flush();
//				Thread.sleep(500);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

}
