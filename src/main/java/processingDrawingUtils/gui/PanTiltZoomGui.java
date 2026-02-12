package processingDrawingUtils.gui;


import controlP5.*;
import processingDrawingUtils.AbstractProcessingDrawer;



public class PanTiltZoomGui
{
    ////////////////////////////////////////////////////////////////
    // PRIVATE CONSTANTS
    ////////////////////////////////////////////////////////////////
    private final float xiScreen;
    private final float xfScreen;
    private final float yiScreen;
    private final float yfScreen;
    
    ////////////////////////////////////////////////////////////////
    // PRIVATE VARIABLES
    ////////////////////////////////////////////////////////////////
    private AbstractProcessingDrawer pd;
    // the ControlP5 object
    private ControlP5 cp5;
    
    // state variables
    private float elevation;
    private float azimuth;
    private float zoom;
    
    // GUI elements
    private Slider elevationSlider;
    private Slider azimuthSlider;
    private Slider zoomSlider;
    
    
    
    ////////////////////////////////////////////////////////////////
    // PUBLIC CONSTRUCTORS
    ////////////////////////////////////////////////////////////////
    
    public PanTiltZoomGui( AbstractProcessingDrawer processingDrawer , int zoomMin , int zoomMax )
    {
        this.pd = processingDrawer;
        // GUI elements parameters
        float alphaGUI = 0.5f * ( pd.width + pd.height );
        float elementsSeparation = alphaGUI/30;  // distance from GUI elements to borders
        float cameraSlidersWidth = alphaGUI/50;
        float zoomSliderWidth = alphaGUI/30;
        
        // we set the constants
        this.xiScreen = 2 * elementsSeparation + zoomSliderWidth;
        this.xfScreen = pd.width - 2 * elementsSeparation - cameraSlidersWidth;
        this.yiScreen = 2 * elementsSeparation + cameraSlidersWidth;
        this.yfScreen = pd.height - elementsSeparation;
        
        // we create the ControlP5 object
        this.cp5 = new ControlP5( pd );
        
        this.elevation = 0.0f;
        this.azimuth = 0.0f;
        this.zoom = Math.min( 700 , zoomMax ); //2500;
        
        // we create the sliders
        this.elevationSlider = this.cp5.addSlider( "elevationSlider" )
                .setBroadcast(false)
                .setLabel( "elevation" )
                .setPosition( pd.width-elementsSeparation-cameraSlidersWidth , 2*elementsSeparation+cameraSlidersWidth )
                .setSize( (int)(cameraSlidersWidth) , (int)(0.5*pd.height-3.0*elementsSeparation-cameraSlidersWidth) )
                .setRange( -pd.HALF_PI , pd.HALF_PI )
                .setValue( this.elevation )
                .setLock( false )
                .plugTo( this , "setElevation" )
                .setBroadcast(true)
                ;
        this.elevationSlider.getCaptionLabel().align( ControlP5.LEFT , ControlP5.BOTTOM_OUTSIDE );
        
        this.azimuthSlider = cp5.addSlider( "azimuthSlider" )
                .setBroadcast(false)
                .setLabel("azimuth")
                .setPosition( 2*elementsSeparation+zoomSliderWidth , elementsSeparation )
                .setSize( (int)(pd.width-4.0*elementsSeparation-zoomSliderWidth-cameraSlidersWidth) , (int)(cameraSlidersWidth) )
                .setRange( 0.0f , pd.TWO_PI )
                .setValue( this.azimuth )
                .plugTo( this , "setAzimuth" )
                .setBroadcast(true)
                ;
        this.azimuthSlider.getCaptionLabel().align( ControlP5.LEFT , ControlP5.BOTTOM_OUTSIDE );
        
        this.zoomSlider = cp5.addSlider( "zoomSlider" )
                .setBroadcast(false)
                .setLabel("zoom")
                .setPosition( elementsSeparation , 2*elementsSeparation+cameraSlidersWidth )
                .setSize( (int)(zoomSliderWidth) , (int)(0.5*pd.height-3.0*elementsSeparation-cameraSlidersWidth) )
                .setRange( zoomMin , zoomMax )
                .setValue( this.zoom )
                .plugTo( this , "setZoom" )
                .setBroadcast(true)
                ;
        this.zoomSlider.getCaptionLabel().align( ControlP5.LEFT , ControlP5.BOTTOM_OUTSIDE );
        
    }
    
    
    
    ////////////////////////////////////////////////////////////////
    // PUBLIC CONSTRUCTORS
    ////////////////////////////////////////////////////////////////
    
    public void setElevation( float theValue )
    {
        this.elevation = theValue;
    }
    
    
    public void setAzimuth( float theValue )
    {
        this.azimuth = theValue;
    }
    
    
    public void setZoom( float theValue )
    {
        this.zoom = theValue;
    }
    
    
    public float getZoom()
    {
        return this.zoom;
    }
    
    
    public void beginView()
    {
        pd.background(0);
        pd.lights();
        
        pd.pushMatrix();
        pd.translate( pd.width/2 , pd.height/2 , 0.0 );
        pd.scale( 1.0 , -1.0 , 1.0 );
        
        pd.scale( zoom );
        pd.rotateX( this.elevation - pd.HALF_PI );
        pd.rotateZ( 1.5f * pd.PI - this.azimuth );
        
        //pd.pointLight(255, 255, 255, 0.5f*pd.width, 0.5f*pd.width, 1000);
    }
    
    
    public void endView()
    {
        pd.popMatrix();
    }
    
    
    public boolean isMouseOnScreen()
    {
        return (  this.xiScreen < pd.mouseX  &&  pd.mouseX < this.xfScreen  &&  this.yiScreen < pd.mouseY  &&  pd.mouseY < this.yfScreen  );
    }
    
}
