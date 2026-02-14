package processingDrawingUtils;


import java.util.List;

import numericalLibrary.types.UnitQuaternion;
import numericalLibrary.types.Vector3;



/**
 * Implements a drawer for IMUs.
 * <p>
 * It delegates the drawing of the frame internally to a {@link FrameWithPoseDrawer},
 * and adds to such {@link FrameWithPoseDrawer} a component that draws the addons of an IMU: angular velocity and acceleration.
 */
public class ImuDrawer
    implements CompositeDrawer
{
    ////////////////////////////////////////////////////////////////
    // PRIVATE CONSTANTS
    ////////////////////////////////////////////////////////////////
    
	/**
	 * Scale factor for the strokeWeight.
	 */
    private static final float STROKE_SCALE = 2.0e-2f;
    
    
    ////////////////////////////////////////////////////////////////
    // PRIVATE VARIABLES
    ////////////////////////////////////////////////////////////////
    
    /**
     * {@link FrameWithPoseDrawer} to which the frame drawing is delegated.
     */
    private FrameWithPoseDrawer frameDrawer;
    
    /**
     * Angular velocity to be drawn.
     */
    private Vector3 angularVelocityMeasurement;
    
    /**
     * Angular velocity to be drawn.
     */
    private Vector3 accelerationMeasurement;
    
    /**
     * Value that controls the size of the drawable elements.
     */
    private float size;
    
    
    
    ////////////////////////////////////////////////////////////////
    // PUBLIC CONSTRUCTORS
    ////////////////////////////////////////////////////////////////
    
    public ImuDrawer( AbstractProcessingDrawer processingDrawer , UnitQuaternion orientationOfFrame , Vector3 positionOfFrame , float size , int color )
    {
        this.frameDrawer = new FrameWithPoseDrawer( processingDrawer , orientationOfFrame , positionOfFrame , size , color );
        this.frameDrawer.addComponent( new ImuAddonsDrawer() );
        this.angularVelocityMeasurement = Vector3.zero();
        this.accelerationMeasurement = Vector3.zero();
        this.size = size;
    }
    
    
    
    ////////////////////////////////////////////////////////////////
    // PUBLIC METHODS
    ////////////////////////////////////////////////////////////////
    
    public void setAngularVelocityMeasurement( Vector3 angularVelocityMeasurement )
    {
    	this.angularVelocityMeasurement.setTo( angularVelocityMeasurement );
    }
    
    
    public void setAccelerationMeasurement( Vector3 accelerationMeasurement )
    {
    	this.accelerationMeasurement.setTo( accelerationMeasurement );
    }
    
    
    public void addComponent( DrawableComponent component )
    {
        this.frameDrawer.addComponent( component );
    }
    
    
    public List<DrawableComponent> getComponentList()
    {
        return this.frameDrawer.getComponentList();
    }
    
    
    public void draw( AbstractProcessingDrawer processingDrawer )
    {
        this.frameDrawer.draw( processingDrawer );
    }
    
    
    
    ////////////////////////////////////////////////////////////////
    /// PRIVATE CLASSES
    ////////////////////////////////////////////////////////////////
    
    private class ImuAddonsDrawer
        implements DrawableComponent
    {
        
        
        public void draw( AbstractProcessingDrawer pd )
        {
        	double f = size;
            pd.strokeWeight( size * STROKE_SCALE );
            // Draw angular velocity.
            pd.stroke( 255 , 0 , 0 , 250 );
            pd.line( 0.0 , 0.0 , 0.0 , angularVelocityMeasurement.x() , angularVelocityMeasurement.y() , angularVelocityMeasurement.z() );
            // Draw acceleration.
            pd.stroke( 0 , 0 , 255 , 250 );
            pd.line( 0.0 , 0.0 , 0.0 , accelerationMeasurement.x() , accelerationMeasurement.y() , accelerationMeasurement.z() );
        }
        
    }
    
}
