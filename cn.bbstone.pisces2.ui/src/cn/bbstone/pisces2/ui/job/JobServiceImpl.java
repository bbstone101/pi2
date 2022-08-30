package cn.bbstone.pisces2.ui.job;

import org.eclipse.core.resources.ResourcesPlugin;
import org.eclipse.core.runtime.ICoreRunnable;
import org.eclipse.core.runtime.jobs.Job;
import org.eclipse.e4.ui.di.UISynchronize;
import org.osgi.service.component.annotations.Component;

@Component(immediate = true)
public class JobServiceImpl implements JobService {


	public JobServiceImpl() {
	}

	public Job newJob(UISynchronize sync, String jobName, IJobTask task, Runnable callback) {
		// startup job for load file list data
		Job job = Job.create(jobName, (ICoreRunnable) monitor -> {
			task.doTask();
			// If you want to update the UI
			sync.asyncExec(callback);
		});
//		job.setUser(true);
		// Start the Job
		job.schedule();
		return job;
	}

	public Job newJobWithProgress(UISynchronize sync, String jobName, String taskName, IJobTask task, Runnable callback) {
		// startup job for load file list data
		Job job = Job.create(jobName, (ICoreRunnable) monitor -> {
			monitor.beginTask(taskName, 100);
			task.doTask();
//			SubMonitor subMonitor = SubMonitor.convert(monitor, 100);
			// convert to SubMonitor and set total number of work units
			// do something long running
//			List<FileListItem> dataList = new ArrayList<FileListItem>(); // fileListService.findAll();
			monitor.worked(30);
//			subMonitor.split(30);

//			subMonitor.setWorkRemaining(70);
			// ...
			// If you want to update the UI
			sync.asyncExec(callback);
		});
		// if set rule, will used progress bar exclusive
		job.setRule(ResourcesPlugin.getWorkspace().getRoot());
//		job.setUser(true);
		// Start the Job
		job.schedule();
		return job;
	}

}
