/**
 * 
 */
package file_rename_gui.managers;

import static com.google.common.base.Preconditions.checkArgument;
import static com.google.common.base.Preconditions.checkNotNull;
import static com.google.common.base.Preconditions.checkState;

import java.util.concurrent.Callable;

import org.apache.log4j.Logger;
import org.eclipse.swt.graphics.Point;
import org.eclipse.ui.IViewPart;
import org.eclipse.ui.IWorkbenchWindow;
import org.eclipse.ui.application.IWorkbenchWindowConfigurer;

import com.google.common.collect.HashMultiset;
import com.google.common.collect.ImmutableMultiset;

import file_rename_gui.models.IModel;
import file_rename_gui.models.impl.EmptyModel;
import file_rename_gui.presenters.FileRenamePresenter;
import file_rename_gui.presenters.IPresenter;
import file_rename_gui.views.IFileRenameView;
import file_rename_gui.views.impl.FileRenameView;

/**
 * @author mckelvym
 * 
 */
public class Manager
{
	private static class Holder
	{
		private static final Manager	INSTANCE	= new Manager();
	}

	private static final Logger	log	= Logger.getLogger(Manager.class);

	public static Manager getInstance()
	{
		return Holder.INSTANCE;
	}

	private IWorkbenchWindowConfigurer											m_WorkbenchWindowConfigurer;

	private IWorkbenchWindow													m_WorkbenchWindow;

	protected HashMultiset<IPresenter<? extends IModel, ? extends IViewPart>>	m_Presenters;

	private Manager()
	{
		m_Presenters = HashMultiset.create();
	}

	/**
	 * @return the m_Presenters
	 */
	public ImmutableMultiset<IPresenter<? extends IModel, ? extends IViewPart>> getPresenters()
	{
		return ImmutableMultiset.copyOf(m_Presenters);
	}

	/**
	 * @return the m_WorkbenchWindow
	 */
	public IWorkbenchWindow getWorkbenchWindow()
	{
		return m_WorkbenchWindow;
	}

	private IPresenter<? extends IModel, ? extends IViewPart> internalInitFileRenamePresenter()
			throws Exception
	{
		return new FileRenamePresenter(new Callable<IModel>()
		{

			@Override
			public IModel call() throws Exception
			{
				return new EmptyModel();
			}
		}, new Callable<IFileRenameView>()
		{

			@Override
			public IFileRenameView call() throws Exception
			{

				return (IFileRenameView) m_WorkbenchWindow.getActivePage()
						.showView(FileRenameView.ID);
			}
		});
	}

	private void internalInitMVP()
	{
		try
		{
			m_Presenters.add(internalInitFileRenamePresenter());
		}
		catch (final Exception e)
		{
			log.error("Unable to create file rename view.", e);
			// TODO SHow error
		}
	}

	private void internalInitWorkbenchWindowConfigurer()
	{
		checkNotNull(m_WorkbenchWindowConfigurer);
		m_WorkbenchWindowConfigurer.setInitialSize(new Point(400, 300));
		m_WorkbenchWindowConfigurer.setShowCoolBar(false);
		m_WorkbenchWindowConfigurer.setShowStatusLine(false);
		m_WorkbenchWindow = m_WorkbenchWindowConfigurer.getWindow();
	}

	public void postStartup()
	{
		checkState(m_WorkbenchWindowConfigurer != null);
		internalInitMVP();
	}

	public void setWorkbenchWindowConfigurer(
			final IWorkbenchWindowConfigurer p_WorkbenchWindowConfigurer)
	{
		checkArgument(p_WorkbenchWindowConfigurer != null);
		checkState(m_WorkbenchWindowConfigurer == null);
		m_WorkbenchWindowConfigurer = p_WorkbenchWindowConfigurer;
		internalInitWorkbenchWindowConfigurer();
	}
}