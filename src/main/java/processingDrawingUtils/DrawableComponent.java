package processingDrawingUtils;



/**
 * Represents a drawable Component in the sense of the Composite design pattern.
 * <p>
 * Classes implementing this interface are meant to draw some information using Processing.
 */
public interface DrawableComponent
{
    ////////////////////////////////////////////////////////////////
    // PUBLIC ABSTRACT METHODS
    ////////////////////////////////////////////////////////////////
    
    /**
     * Draws the component.
     */
    public void draw( AbstractProcessingDrawer processingDrawer );
    
}
