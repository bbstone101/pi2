package cn.bbstone.pisces2.ui.parts.mock;

import org.eclipse.jface.viewers.ILabelProviderListener;
import org.eclipse.jface.viewers.ITableLabelProvider;
import org.eclipse.swt.graphics.Image;

import cn.bbstone.pisces2.model.FileListItem;

public class FileListLabelProvider implements ITableLabelProvider {

	@Override
	public void addListener(ILabelProviderListener listener) {
		// TODO Auto-generated method stub

	}

	@Override
	public void dispose() {
		// TODO Auto-generated method stub

	}

	@Override
	public boolean isLabelProperty(Object element, String property) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void removeListener(ILabelProviderListener listener) {
		// TODO Auto-generated method stub

	}

	@Override
	public Image getColumnImage(Object element, int columnIndex) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getColumnText(Object element, int columnIndex) {
		String result = "";
		FileListItem task = (FileListItem) element;
        switch (columnIndex) {
            case 0:  // COMPLETED_COLUMN
            	result = "File No.";
                break;
            case 1 :
                result = "File Cat.";
                break;
            case 2 :
                result = "File RPath.";
                break;
            default:
            	
            }
        return result;
	}

}
