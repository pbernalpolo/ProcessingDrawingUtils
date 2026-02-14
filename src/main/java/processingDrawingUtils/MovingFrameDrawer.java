package processingDrawingUtils;


import java.util.ArrayList;
import java.util.List;

import kalmanFilterLibrary.stateModels.MovingFrame;
import numericalLibrary.types.UnitQuaternion;
import numericalLibrary.types.Vector3;
import processing.core.PShape;



/**
 * Implements a drawer for {@link MovingFrame}.
 * <p>
 * Implements the {@link CompositeDrawer} interface, so it can be a container for other {@link DrawableComponent}s.
 */
public class MovingFrameDrawer
    implements CompositeDrawer
{
    ////////////////////////////////////////////////////////////////
    // PRIVATE CONSTANTS
    ////////////////////////////////////////////////////////////////
    
    /**
     * Scales the stroke weight used to draw lines.
     */
    private static final float STROKE_SCALE = 4.0e-3f;
    
    
    ////////////////////////////////////////////////////////////////
    // PRIVATE VARIABLES
    ////////////////////////////////////////////////////////////////
    
    /**
     * {@link MovingFrame} to be drawn.
     */
    private MovingFrame movingFrame;
    
    /**
     * {@link PShape} that represents the frame to be drawn.
     */
    private PShape rfShape;
    
    /**
     * {@link List} of components contained in this {@link CompositeDrawer}.
     */
    private List<DrawableComponent> componentList;
    
    /**
     * Size of the frame stored to compute a stroke weight that produces visually appealing results.
     */
    private float size;
    
    
    
    ////////////////////////////////////////////////////////////////
    // PUBLIC CONSTRUCTORS
    ////////////////////////////////////////////////////////////////
    
    /**
     * Constructs a {@link MovingFrameDrawer}.
     * 
     * @param processingDrawer  {@link AbstractProcessingDrawer} used to draw the {@link DrawableComponent}s.
     * @param movingFrame    {@link MovingFrame} to be drawn.
     * @param theSize   parameter controlling the size of the reference frame to be drawn.
     * @param theColor  color of the reference frame to be drawn.
     */
    public MovingFrameDrawer( AbstractProcessingDrawer processingDrawer , MovingFrame movingFrame , float theSize , int theColor )
    {
        this.movingFrame = movingFrame;
        this.rfShape = processingDrawer.generateReferenceFramePShape( theSize , theColor );
        this.componentList = new ArrayList<DrawableComponent>();
        this.size = theSize;
    }
    
    
    
    ////////////////////////////////////////////////////////////////
    // PUBLIC METHODS
    ////////////////////////////////////////////////////////////////
    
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
     * That includes drawing the frame, its velocity (green), angular velocity (red), and acceleration (blue).
     * <p>
     * It also draws all the {@link DrawableComponent}s contained in this {@link CompositeDrawer} taking as reference frame the frame with orientation drawn by {@code this}.
     */
    public void draw( AbstractProcessingDrawer pd )
    {
        // Push the current transformation matrix onto the matrix stack.
        pd.pushMatrix();
        // Translation from reference frame to this frame.
        Vector3 posRRF = this.movingFrame.positionFromReferenceFrame();
        pd.translate( posRRF.x() , posRRF.y() , posRRF.z() );
        // Draw the velocity vector.
        pd.strokeWeight( this.size * STROKE_SCALE );
        pd.stroke( pd.color( 0 , 255 , 0 ) );
        Vector3 velocity = this.movingFrame.velocityFromReferenceFrame();
        pd.line( 0.0 , 0.0 , 0.0 , velocity.x() , velocity.y() , velocity.z() );
        // Rotation from this frame to reference frame.
        UnitQuaternion qRF = this.movingFrame.orientationFromThisToReferenceFrame();
        Vector3 axisRF = qRF.axis();
        pd.rotate( qRF.angle() , axisRF.x() , axisRF.y() , axisRF.z() );
        // Draw the angular velocity vector.
        pd.stroke( pd.color( 255 , 0 , 0 ) );
        Vector3 angularVelocity = this.movingFrame.angularVelocity();
        pd.line( 0.0 , 0.0 , 0.0 , angularVelocity.x() , angularVelocity.y() , angularVelocity.z() );
        // Draw the acceleration vector.
        pd.stroke( pd.color( 0 , 0 , 255 ) );
        Vector3 acceleration = this.movingFrame.acceleration();
        pd.line( 0.0 , 0.0 , 0.0 , acceleration.x() , acceleration.y() , acceleration.z() );
        // Draw this reference frame.
        pd.shape( this.rfShape );
        // Draw components of this reference frame.
        this.drawComponents( pd );
        // Pop the current transformation matrix off the matrix stack. 
        pd.popMatrix();
    }
    
}
