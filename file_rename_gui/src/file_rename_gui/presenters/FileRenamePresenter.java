/**
 * 
 */
package file_rename_gui.presenters;

import java.util.concurrent.Callable;

import file_rename_gui.models.IModel;
import file_rename_gui.views.IFileRenameView;

/**
 * @author mckelvym
 * 
 */
public class FileRenamePresenter extends
		AbstractPresenter<IModel, IFileRenameView>
{
	public FileRenamePresenter(final Callable<IModel> p_ModelCallable,
			final Callable<IFileRenameView> p_ViewCallable) throws Exception
	{
		super(p_ModelCallable, p_ViewCallable);
	}
}
