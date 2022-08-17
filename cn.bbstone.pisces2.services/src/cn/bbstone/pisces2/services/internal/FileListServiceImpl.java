package cn.bbstone.pisces2.services.internal;

import java.util.ArrayList;
import java.util.List;

import org.osgi.service.component.annotations.Component;

import cn.bbstone.pisces2.comm.fli.FliIndex;
import cn.bbstone.pisces2.model.FileListItem;
import cn.bbstone.pisces2.model.FileListService;
import cn.bbstone.pisces2.util.FLIUtil;

@Component
public class FileListServiceImpl implements FileListService {

	private List<FileListItem> fileListItems = new ArrayList<>();
	private int count = 0;
	
	@Override
	public List<FileListItem> findAll() {
//		if (fileListItems != null && fileListItems.size() > 0) return fileListItems;
//		fileListItems = new ArrayList<>();
		fileListItems.clear();
		List<FliIndex> linesFliIndexs = FLIUtil.readServerAllIndexLines();
		linesFliIndexs.stream().forEach(e -> fileListItems.add(convertToFileListItem(e)));
		
//		count = (int)FLIUtil.getServerIndexCount();
		
//		String fileRPath  = "/workspaceBizSD/.metadata/.plugins/org.eclipse.jdt.core/1019992399.index";
//		String dirRPath = "/workspaceBizSD/.metadata/.plugins/org.eclipse.jdt.core/";
//		for (int i = 0; i < 10; i++) {
//			FileListItem item = new FileListItem();
//			item.setFileNo(i + 1);
//			item.setFileCat(i%2 == 0 ? "D" : "F");
//			item.setRpath(i%2 == 0 ? dirRPath : fileRPath);
//			fileListItems.add(item);
//		}
		return fileListItems;
	}

	private FileListItem convertToFileListItem(FliIndex index) {
		FileListItem item = new FileListItem();
		item.setFileNo(index.getFileNo());
		item.setFileCat(index.getFileCat());
		item.setRpath(index.getRpath());
		return item;
	}
	
	public int itemCount() {
		count = (int)FLIUtil.getServerIndexCount();
		return count;
	}

	
}
