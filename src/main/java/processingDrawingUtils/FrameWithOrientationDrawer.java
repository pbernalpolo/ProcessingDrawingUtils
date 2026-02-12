package processingDrawingUtils;


import java.util.ArrayList;
import java.util.List;

import numericalLibrary.types.UnitQuaternion;
import numericalLibrary.types.Vector3;
import processing.core.PShape;



/**
 * Implements a drawer for frames with orientation.
 * <p>
 * Implements the {@link CompositeDrawer} interface, so it can be a container for other {@link DrawableComponent}s.
 */
public class FrameWithOrientationDrawer
    implements CompositeDrawer
{
    ////////////////////////////////////////////////////////////////
    // PRIVATE VARIABLES
    ////////////////////////////////////////////////////////////////
    
    /**
     * {@link UnitQuaternion} describing the orientation of the frame.
     */
    private UnitQuaternion frameOrientation;
    
    /**
     * {@link PShape} that represents the frame to be drawn.
     */
    private PShape rfShape;
    
    /**
     * {@link List} of components contained in this {@link CompositeDrawer}.
     */
    private List<DrawableComponent> componentList;
    
    
    ////////////////////////////////////////////////////////////////
    // PUBLIC CONSTRUCTORS
    ////////////////////////////////////////////////////////////////
    
    /**
     * Constructs a {@link FrameWithOrientationDrawer}.
     * 
     * @param processingDrawer  {@link AbstractProcessingDrawer} used to draw the {@link DrawableComponent}s.
     * @param orientationOfFrame    {@link UnitQuaternion} that describes the orientation of the frame.
     * @param theSize   parameter controlling the size of the reference frame to be drawn.
     * @param theColor  color of the reference frame to be drawn.
     */
    public FrameWithOrientationDrawer( AbstractProcessingDrawer processingDrawer , UnitQuaternion orientationOfFrame , float theSize , int theColor )
    {
        this.frameOrientation = orientationOfFrame;
        this.rfShape = processingDrawer.generateReferenceFramePShape( theSize , theColor );
        this.componentList = new ArrayList<DrawableComponent>();
    }
    
    
    
    ////////////////////////////////////////////////////////////////
    // PUBLIC METHODS
    ////////////////////////////////////////////////////////////////
    
    /**
     * Sets the orientation of the frame relative to the reference frame.
     * <p>
     * Updates the internal reference, so changes in the input quaternion will be reflected in the drawing.
     * 
     * @param qFR   {@link UnitQuaternion} that defines the rotation transformation from frame to reference frame.
     */
    public void setOrientationFrameToReferenceFrame( UnitQuaternion qFR )
    {
        this.frameOrientation = qFR;
    }
    
    
    /**
     * {@inheritDoc}
     */
    public void addComponent( DrawableComponent component )
    {
        this.componentList.add( component );
    }
    
    
    /**
     * {@inheritDoc}
     */
    public List<DrawableComponent> getComponentList()
    {
        return this.componentList;
    }
    
    
    /**
     * {@inheritDoc}
     * <p>
     * It also draws all the {@link DrawableComponent}s contained in this {@link CompositeDrawer} taking as reference frame the frame with orientation drawn by {@code this}.
     */
    public void draw( AbstractProcessingDrawer pd )
    {
        // Push the current transformation matrix onto the matrix stack.
        pd.pushMatrix();
        // Rotation from this frame to reference frame.
        UnitQuaternion qRF = this.frameOrientation;
        Vector3 axisRF = qRF.axis();
        pd.rotate( qRF.angle() , axisRF.x() , axisRF.y() , axisRF.z() );
        // Draw this reference frame.
        pd.shape( this.rfShape );
        // Draw components of this reference frame.
        this.drawComponents( pd );
        // Pop the current transformation matrix off the matrix stack. 
        pd.popMatrix();
    }
    
}
