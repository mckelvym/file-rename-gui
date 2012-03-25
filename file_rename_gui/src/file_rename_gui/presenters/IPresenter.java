package file_rename_gui.presenters;

import org.eclipse.ui.IViewPart;

import file_rename_gui.models.IModel;

public interface IPresenter<M extends IModel, V extends IViewPart>
{

	/**
	 * @return the m_Model
	 */
	public abstract M getModel();

	/**
	 * @return the m_View
	 */
	public abstract V getView();

}