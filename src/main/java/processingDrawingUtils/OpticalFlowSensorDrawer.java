package processingDrawingUtils;


import java.util.List;

import numericalLibrary.types.UnitQuaternion;
import numericalLibrary.types.Vector2;
import numericalLibrary.types.Vector3;
import processing.core.PConstants;



/**
 * Implements a drawer for optical flow sensors.
 * <p>
 * It delegates the drawing of the frame internally to a {@link FrameWithPoseDrawer},
 * and adds to such {@link FrameWithPoseDrawer} a component that draws the addons of a camera: image projected on camera plane.
 */
public class OpticalFlowSensorDrawer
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
     * Optical flow measurement to be drawn.
     */
    private Vector2 opticalFlowMeasurement;
    
    /**
     * Distance measurement to be drawn.
     */
    private double distanceMeasurement;
    
    /**
     * Value that controls the size of the drawable elements.
     */
    private float size;
    
    
    
    ////////////////////////////////////////////////////////////////
    // PUBLIC CONSTRUCTORS
    ////////////////////////////////////////////////////////////////
    
    public OpticalFlowSensorDrawer( AbstractProcessingDrawer processingDrawer , UnitQuaternion orientationOfFrame , Vector3 positionOfFrame , float size , int color )
    {
        this.frameDrawer = new FrameWithPoseDrawer( processingDrawer , orientationOfFrame , positionOfFrame , size , color );
        this.frameDrawer.addComponent( new OpticalFlowSensorAddonsDrawer() );
        this.opticalFlowMeasurement = Vector2.zero();
        this.size = size;
    }
    
    
    
    ////////////////////////////////////////////////////////////////
    // PUBLIC METHODS
    ////////////////////////////////////////////////////////////////
    
    public void setOpticalFlowMeasurement( Vector2 opticalFlowMeasurement )
    {
        this.opticalFlowMeasurement.setTo( opticalFlowMeasurement );
    }
    
    
    public void setDistanceMeasurement( double distanceMeasurement )
    {
    	this.distanceMeasurement = distanceMeasurement;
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
    
    private class OpticalFlowSensorAddonsDrawer
        implements DrawableComponent
    {
        
        
        public void draw( AbstractProcessingDrawer pd )
        {
        	double f = size;
            pd.beginShape( PConstants.LINES );
            pd.strokeWeight( size * STROKE_SCALE );
            // Draw distance measurement.
            pd.stroke( 128 , 0 , 255 );
            pd.line( 0.0 , 0.0 , 0.0  ,  0.0 , 0.0 , distanceMeasurement );
            // Draw optical axis.
            pd.stroke( 255 , 255 , 255 , 50 );
            pd.line( 0 , 0 , 0  ,  0.0 , 0.0 , f );
            // Draw optical flow.
            pd.stroke( 255 , 0 , 255 );
            pd.strokeWeight( size * STROKE_SCALE );
            pd.line( 0 , 0 , f  ,  opticalFlowMeasurement.x() * f , opticalFlowMeasurement.y() * f , f );
            pd.endShape();
        }
        
    }
    
}
