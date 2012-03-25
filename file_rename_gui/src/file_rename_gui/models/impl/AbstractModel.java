/**
 * 
 */
package file_rename_gui.models.impl;

import com.google.common.base.Objects;

import file_rename_gui.models.IModel;

/**
 * @author mckelvym
 * 
 */
public abstract class AbstractModel implements IModel
{

	/**
	 * 
	 */
	public AbstractModel()
	{

	}

	/*
	 * (non-Javadoc)
	 * @see file_rename_gui.models.IModel#getModelName()
	 */
	@Override
	public String getModelName()
	{
		return Objects.toStringHelper(this).toString();
	}

}
