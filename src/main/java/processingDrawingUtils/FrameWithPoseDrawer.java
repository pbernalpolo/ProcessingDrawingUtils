package processingDrawingUtils;


import java.util.List;

import numericalLibrary.types.UnitQuaternion;
import numericalLibrary.types.Vector3;



/**
 * Implements a drawer for frames with pose.
 * <p>
 * Implements the {@link CompositeDrawer} interface, so it can be a container for other {@link DrawableComponent}s.
 * <p>
 * It is composed of a {@link FrameWithOrientationDrawer} to which the responsibility of drawing the frame is delegated.
 * This class adds the position displacement on top of the functionality provided by {@link FrameWithOrientationDrawer}.
 */
public class FrameWithPoseDrawer
    implements CompositeDrawer
{
    ////////////////////////////////////////////////////////////////
    // PRIVATE VARIABLES
    ////////////////////////////////////////////////////////////////
    
    /**
     * Position of the frame.
     */
    private Vector3 framePosition;
    
    /**
     * {@link FrameWithOrientationDrawer} wrapped by this framewith
     */
    private FrameWithOrientationDrawer frameWithOrientationDrawer;
    
    
    
    ////////////////////////////////////////////////////////////////
    // PUBLIC CONSTRUCTORS
    ////////////////////////////////////////////////////////////////
    
    /**
     * Constructs a {@link FrameWithPoseDrawer}.
     * 
     * @param theProcessingDrawer   {@link AbstractProcessingDrawer} used to draw the {@link DrawableComponent}s.
     * @param orientationOfFrame    {@link UnitQuaternion} that describes the orientation of the frame.
     * @param positionOfFrame   {@link Vector3} that describes the position of the frame.
     * @param theSize   parameter controlling the size of the reference frame to be drawn.
     * @param theColor  color of the reference frame to be drawn.
     */
    public FrameWithPoseDrawer( AbstractProcessingDrawer theProcessingDrawer , UnitQuaternion orientationOfFrame , Vector3 positionOfFrame , float theSize , int theColor )
    {
        this.frameWithOrientationDrawer = new FrameWithOrientationDrawer( theProcessingDrawer , orientationOfFrame , theSize , theColor );
        this.framePosition = positionOfFrame;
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
        this.frameWithOrientationDrawer.setOrientationFrameToReferenceFrame( qFR );
    }
    
    
    /**
     * Sets the position of this frame relative to its reference frame.
     * <p>
     * Updates the internal reference, so changes in the input {@link Vector3} will be reflected in the drawing.
     * 
     * @param positionRelativeToReferenceFrame  {@link Vector3} that describes the position of this frame relative to its reference frame.
     */
    public void setPositionRelativeToReferenceFrame( Vector3 positionRelativeToReferenceFrame )
    {
        this.framePosition = positionRelativeToReferenceFrame;
    }
    
    
    /**
     * {@inheritDoc}
     */
    public void addComponent( DrawableComponent component )
    {
        this.frameWithOrientationDrawer.addComponent( component );
    }
    
    
    /**
     * {@inheritDoc}
     */
    public List<DrawableComponent> getComponentList()
    {
        return this.frameWithOrientationDrawer.getComponentList();
    }
    
    
    /**
     * {@inheritDoc}
     * <p>
     * It also draws all the {@link DrawableComponent}s contained in this {@link CompositeDrawer} taking as reference frame the frame with pose drawn by {@code this}.
     */
    public void draw( AbstractProcessingDrawer pd )
    {
        // Push the current transformation matrix onto the matrix stack.
        pd.pushMatrix();
        // Translation from reference frame to this frame.
        Vector3 posRRF = this.framePosition;
        pd.translate( posRRF.x() , posRRF.y() , posRRF.z() );
        // Delegate the drawing of the frame to the FrameWithOrientationDrawer.
        this.frameWithOrientationDrawer.draw( pd );
        // Pop the current transformation matrix off the matrix stack. 
        pd.popMatrix();
    }
    
}
