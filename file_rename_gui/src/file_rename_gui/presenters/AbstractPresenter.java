/**
 * 
 */
package file_rename_gui.presenters;

import static com.google.common.base.Preconditions.checkArgument;
import static com.google.common.base.Preconditions.checkNotNull;

import java.util.concurrent.Callable;

import org.eclipse.ui.IViewPart;

import file_rename_gui.models.IModel;

/**
 * @author mckelvym
 * 
 */
public abstract class AbstractPresenter<M extends IModel, V extends IViewPart>
		implements IPresenter<M, V>
{
	protected final M	m_Model;

	protected final V	m_View;

	public AbstractPresenter(final Callable<M> p_ModelCallable,
			final Callable<V> p_ViewCallable) throws Exception
	{
		checkArgument(p_ModelCallable != null);
		checkArgument(p_ViewCallable != null);
		m_Model = checkNotNull(p_ModelCallable.call());
		m_View = checkNotNull(p_ViewCallable.call());
	}

	/*
	 * (non-Javadoc)
	 * @see file_rename_gui.presenters.IPresenter#getModel()
	 */
	@Override
	public M getModel()
	{
		return m_Model;
	}

	/*
	 * (non-Javadoc)
	 * @see file_rename_gui.presenters.IPresenter#getView()
	 */
	@Override
	public V getView()
	{
		return m_View;
	}
}
