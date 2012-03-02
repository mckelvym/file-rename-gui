package file_rename_gui;

import org.eclipse.ui.IPageLayout;
import org.eclipse.ui.IPerspectiveFactory;

/**
 * @author mckelvym
 */
public class Perspective implements IPerspectiveFactory
{
	public static String	ID	= Perspective.class.getName().toLowerCase();

	@Override
	public void createInitialLayout(final IPageLayout layout)
	{
		layout.setEditorAreaVisible(false);
		layout.setFixed(true);

	}

}
