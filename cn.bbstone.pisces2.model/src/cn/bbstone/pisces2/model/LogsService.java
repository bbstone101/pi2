package cn.bbstone.pisces2.model;

import cn.bbstone.e4.ui.logview.LogsIOConsole;

public interface LogsService {
	
	void setIOConsole(LogsIOConsole logIOConsole);
	
	void printLog(String log);

}
