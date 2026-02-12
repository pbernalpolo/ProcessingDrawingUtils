package processingDrawingUtils;


import java.util.List;



/**
 * Represents a Composite in the sense of the Composite design pattern.
 */
public interface CompositeDrawer
    extends DrawableComponent
{
    ////////////////////////////////////////////////////////////////
    // PUBLIC CONSTRUCTORS
    ////////////////////////////////////////////////////////////////
    
    /**
     * Adds a {@link DrawableComponent} to {@code this} {@link CompositeDrawer}.
     * 
     * @param component     {@link DrawableComponent} to be added to {@code this} {@link CompositeDrawer}.
     */
    public void addComponent( DrawableComponent component );
    
    
    /**
     * Returns the list of {@link DrawableComponent}s contained in {@code this} {@link CompositeDrawer}.
     * 
     * @return  list of {@link DrawableComponent}s contained in {@code this} {@link CompositeDrawer}.
     */
    public List<DrawableComponent> getComponentList();
    
    
    /**
     * Draws the {@link DrawableComponent}s contained in {@code this} {@link CompositeDrawer}.
     * 
     * @param processingDrawer  {@link AbstractProcessingDrawer} used to draw the {@link DrawableComponent}s.
     */
    public default void drawComponents( AbstractProcessingDrawer processingDrawer )
    {
        for( DrawableComponent component : this.getComponentList() ) {
            component.draw( processingDrawer );
        }
    }
    
}
