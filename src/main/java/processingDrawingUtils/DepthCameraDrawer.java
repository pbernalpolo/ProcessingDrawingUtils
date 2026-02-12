package processingDrawingUtils;


import java.util.List;

import numericalLibrary.types.UnitQuaternion;
import numericalLibrary.types.Vector3;
import processing.core.PConstants;
import processing.core.PImage;



/**
 * Implements a drawer for depth camera frames.
 * <p>
 * It delegates the drawing of the camera internally to {@link CameraDrawer},
 * and adds to such {@link CameraDrawer} a component that draws the addons of a depth camera: the point cloud.
 */
public class DepthCameraDrawer
    implements CompositeDrawer
{
    ////////////////////////////////////////////////////////////////
    // PRIVATE VARIABLES
    ////////////////////////////////////////////////////////////////
    
	/**
	 * {@link CameraDrawer} to which the camera drawing is delegated.
	 */
    private CameraDrawer cameraDrawer;
    private List<Vector3> pointCloud;
    private float size;
    private int color;
    
    
    
    ////////////////////////////////////////////////////////////////
    // PUBLIC CONSTRUCTORS
    ////////////////////////////////////////////////////////////////
    
    public DepthCameraDrawer( AbstractProcessingDrawer processingDrawer , UnitQuaternion orientationOfFrame , Vector3 positionOfFrame , float theSize , int theColor )
    {
    	this.cameraDrawer = new CameraDrawer( processingDrawer , orientationOfFrame , positionOfFrame , theSize , theColor );
    	this.cameraDrawer.addComponent( new DepthCameraAddonsDrawer() );
    	this.size = theSize * 1.0e-1f;
    	this.color = theColor;
    }
    
    
    
    ////////////////////////////////////////////////////////////////
    // PUBLIC METHODS
    ////////////////////////////////////////////////////////////////
    
    public void setImage( PImage image )
    {
    	this.cameraDrawer.setImage( image );
    }
    
    
    public void setPointCloud( List<Vector3> pointCloud )
    {
    	this.pointCloud = pointCloud;
    }
    
    
    public void addComponent( DrawableComponent component )
    {
    	this.cameraDrawer.addComponent( component );
    }
    
    
    public List<DrawableComponent> getComponentList()
    {
        return this.cameraDrawer.getComponentList();
    }
    
    
    public void draw( AbstractProcessingDrawer processingDrawer )
    {
        this.cameraDrawer.draw( processingDrawer );
    }
    
    
    
    ////////////////////////////////////////////////////////////////
    // PRIVATE CLASSES
    ////////////////////////////////////////////////////////////////
    
    private class DepthCameraAddonsDrawer
        implements DrawableComponent
    {
        
        public void draw( AbstractProcessingDrawer pd )
        {
            if( pointCloud == null ) {
            	return;
            }
            pd.stroke( color );
            pd.strokeWeight( size );
            pd.beginShape( PConstants.POINTS );
            for( Vector3 point : pointCloud ) {
            	pd.vertex( point.x() , point.y() , point.z() );
            }
            pd.endShape();
        }
        
    }
    
}
