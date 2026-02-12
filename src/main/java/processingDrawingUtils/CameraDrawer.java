package processingDrawingUtils;


import java.util.List;

import numericalLibrary.types.UnitQuaternion;
import numericalLibrary.types.Vector2;
import numericalLibrary.types.Vector3;
import processing.core.PConstants;
import processing.core.PImage;



/**
 * Implements a drawer for camera frames.
 * <p>
 * It delegates the drawing of the frame internally to a {@link FrameWithPoseDrawer},
 * and adds to such {@link FrameWithPoseDrawer} a component that draws the addons of a camera: image projected on camera plane.
 */
public class CameraDrawer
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
     * Image to be drawn on the camera plane.
     */
    private PImage image;
    
    /**
     * Value that controls the size of the drawable elements.
     */
    private float size;
    
    
    
    ////////////////////////////////////////////////////////////////
    // PUBLIC CONSTRUCTORS
    ////////////////////////////////////////////////////////////////
    
    public CameraDrawer( AbstractProcessingDrawer processingDrawer , UnitQuaternion orientationOfFrame , Vector3 positionOfFrame , float theSize , int theColor )
    {
        this.frameDrawer = new FrameWithPoseDrawer( processingDrawer , orientationOfFrame , positionOfFrame , theSize , theColor );
        this.frameDrawer.addComponent( new CameraAddonsDrawer() );
        this.size = theSize;
    }
    
    
    
    ////////////////////////////////////////////////////////////////
    // PUBLIC METHODS
    ////////////////////////////////////////////////////////////////
    
    public void setImage( PImage image )
    {
        this.image = image;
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
    // PRIVATE CLASSES
    ////////////////////////////////////////////////////////////////
    
    private class CameraAddonsDrawer
        implements DrawableComponent
    {
        
        
        public void draw( AbstractProcessingDrawer pd )
        {
            double f = size;
            Vector2 uvTR = Vector2.fromComponents( 1.0 , 1.0 );
            Vector2 uvTL = Vector2.fromComponents( -1.0 , 1.0 );
            Vector2 uvBL = Vector2.fromComponents( -1.0 , -1.0 );
            Vector2 uvBR = Vector2.fromComponents( 1.0 , -1.0 );
            pd.beginShape( PConstants.LINES );
            pd.stroke( 255 , 255 , 255 , 50 );
            pd.strokeWeight( size * STROKE_SCALE );
            pd.line( 0 , 0 , 0  ,  (float)(f * uvTL.x()) , (float)(f * uvTL.y()) , (float)f );
            pd.line( 0 , 0 , 0  ,  (float)(f * uvTR.x()) , (float)(f * uvTR.y()) , (float)f );
            pd.line( 0 , 0 , 0  ,  (float)(f * uvBR.x()) , (float)(f * uvBR.y()) , (float)f );
            pd.line( 0 , 0 , 0  ,  (float)(f * uvBL.x()) , (float)(f * uvBL.y()) , (float)f );
            pd.endShape();
            if( image != null ) {
                Vector2 uvTRe = Vector2.fromComponents( 1.0 , 1.0 );
                Vector2 uvTLe = Vector2.fromComponents( -1.0 , 1.0 );
                Vector2 uvBLe = Vector2.fromComponents( -1.0 , -1.0 );
                Vector2 uvBRe = Vector2.fromComponents( 1.0 , -1.0 );
                pd.beginShape();
                pd.texture( image );
                pd.vertex( (float)(f * uvTLe.x()) , (float)(f * uvTLe.y()) , (float)f  ,  0           , 0            );
                pd.vertex( (float)(f * uvTRe.x()) , (float)(f * uvTRe.y()) , (float)f  ,  image.width , 0            );
                pd.vertex( (float)(f * uvBRe.x()) , (float)(f * uvBRe.y()) , (float)f  ,  image.width , image.height );
                pd.vertex( (float)(f * uvBLe.x()) , (float)(f * uvBLe.y()) , (float)f  ,  0           , image.height );
                pd.endShape();
            }
        }
        
    }
    
}
