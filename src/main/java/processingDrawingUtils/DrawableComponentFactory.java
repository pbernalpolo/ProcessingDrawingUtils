package processingDrawingUtils;


import java.util.HashMap;
import java.util.Map;

import kalmanFilterLibrary.stateModels.MovingFrame;
import numericalLibrary.types.UnitQuaternion;
import numericalLibrary.types.Vector3;



/**
 * Implements a factory to create {@link DrawableComponent}s needed in multiple scenarios.
 */
public class DrawableComponentFactory
{
    ////////////////////////////////////////////////////////////////
    // PRIVATE VARIABLES
    ////////////////////////////////////////////////////////////////
    
    /**
     * {@link AbstractProcessingDrawer} used to draw the {@link DrawableComponent}s.
     * It is also used to define the map i {@link #generateIdToColorMap()}.
     */
    private final AbstractProcessingDrawer pd;
    
    /**
     * Map from id to color.
     * Used to assign colors depending on the input id.
     */
    private final Map<Byte,Integer> idToColorMap;
    
    
    
    ////////////////////////////////////////////////////////////////
    // PUBLIC CONSTRUCTORS
    ////////////////////////////////////////////////////////////////
    
    /**
     * Constructs a {@link DrawableComponentFactory}.
     * 
     * @param processingDrawer  {@link AbstractProcessingDrawer} used to draw the {@link DrawableComponent}s.
     */
    public DrawableComponentFactory( AbstractProcessingDrawer processingDrawer )
    {
        this.pd = processingDrawer;
        this.idToColorMap = generateIdToColorMap();
    }
    
    
    
    ////////////////////////////////////////////////////////////////
    // PUBLIC METHODS
    ////////////////////////////////////////////////////////////////
    
    /**
     * Creates a {@link FrameWithPoseDrawer} to draw the origin.
     * 
     * @return  {@link FrameWithPoseDrawer} to draw the origin.
     */
    public FrameWithPoseDrawer createOriginFrameDrawer()
    {
        return new FrameWithPoseDrawer( pd , UnitQuaternion.one() , Vector3.zero() , 0.1f , pd.color(100,100,100,200) );
    }
    
    
    /**
     * Creates a {@link MovingFrameDrawer} to draw the navigation frame.
     * 
     * @param navigationFrame   {@link MovingFrame} that describes the navigation frame.
     * @return  {@link MovingFrameDrawer} to draw the navigation frame.
     */
    public MovingFrameDrawer createNavigationFrameDrawer( MovingFrame navigationFrame )
    {
        return new MovingFrameDrawer( pd , navigationFrame , 0.1f , pd.color(255,255,255) );
    }
    
    
    /**
     * Creates a {@link FrameWithPoseDrawer} to draw the pose of IMUs.
     * 
     * @param sensorId  id of the IMU to be drawn.
     * @param imuOrientation    {@link UnitQuaternion} that describes the orientation of the IMU.
     * @param imuPosition   {@link Vector3} that describes the position of the IMU.
     * @return  {@link FrameWithPoseDrawer} to draw the pose of IMUs.
     */
    public ImuDrawer createImuFrameDrawer( byte sensorId , UnitQuaternion imuOrientation , Vector3 imuPosition )
    {
        return new ImuDrawer( pd , imuOrientation , imuPosition , 0.02f , idToColorMap.get( sensorId ) );
    }
    
    
    /**
     * Creates a {@link CameraDrawer} to draw the pose of cameras.
     * 
     * @param sensorId  id of the camera to be drawn.
     * @param cameraOrientation     {@link UnitQuaternion} that describes the orientation of the camera.
     * @param cameraPosition    {@link Vector3} that describes the position of the camera.
     * @return  {@link CameraDrawer} to draw the pose of cameras.
     */
    public CameraDrawer createCameraFrameDrawer( byte sensorId , UnitQuaternion cameraOrientation , Vector3 cameraPosition )
    {
        return new CameraDrawer( pd , cameraOrientation , cameraPosition , 0.02f , idToColorMap.get( sensorId ) );
    }
    
    
    /**
     * Creates a {@link DepthCameraDrawer} to draw the pose of cameras.
     * 
     * @param sensorId  id of the camera to be drawn.
     * @param cameraOrientation     {@link UnitQuaternion} that describes the orientation of the camera.
     * @param cameraPosition    {@link Vector3} that describes the position of the camera.
     * @return  {@link DepthCameraDrawer} to draw the pose of cameras.
     */
    public DepthCameraDrawer createDepthCameraFrameDrawer( byte sensorId , UnitQuaternion cameraOrientation , Vector3 cameraPosition )
    {
        return new DepthCameraDrawer( pd , cameraOrientation , cameraPosition , 0.02f , pd.color( 0 , 255 , 255 ) );
    }
    
    
    public OpticalFlowSensorDrawer createOpticalFlowSensorDrawer( byte sensorId , UnitQuaternion sensorOrientation , Vector3 sensorPosition )
    {
    	return new OpticalFlowSensorDrawer( pd , sensorOrientation , sensorPosition , 0.02f , idToColorMap.get( sensorId ) );
    }
    
    
    
    ////////////////////////////////////////////////////////////////
    // PRIVATE METHODS
    ////////////////////////////////////////////////////////////////
    
    /**
     * Generates the map that assigns to each id a color.
     * It is used to assign colors to sensor frames consistently among different applications.
     * 
     * @return  map that assigns to each id a color.
     */
    private Map<Byte,Integer> generateIdToColorMap()
    {
        Map<Byte,Integer> map = new HashMap<Byte,Integer>();
        map.put( (byte)11 , pd.color( 255 , 0 , 0 ) );
        map.put( (byte)21 , pd.color( 0 , 255 , 0 ) );
        map.put( (byte)31 , pd.color( 0 , 0 , 255 ) );
        map.put( (byte)41 , pd.color( 255 , 255 , 0 ) );
        map.put( (byte)51 , pd.color( 255 , 0 , 255 ) );
        map.put( (byte)100 , pd.color( 0 , 255 , 255 ) );
        map.put( (byte)81 , pd.color( 128 , 0 , 0 ) );
        map.put( (byte)82 , pd.color( 0 , 128 , 0 ) );
        map.put( (byte)83 , pd.color( 0 , 0 , 128 ) );
        map.put( (byte)84 , pd.color( 128 , 128 , 0 ) );
        return map;
    }
    
}
