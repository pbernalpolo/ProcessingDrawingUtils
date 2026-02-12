package processingDrawingUtils;


import processing.core.PApplet;
import processing.core.PShape;
//import sensors.gnsss.NoisyGnssReceiver;




public abstract class AbstractProcessingDrawer
    extends PApplet
{
    ////////////////////////////////////////////////////////////////
    // PRIVATE VARIABLES
    ////////////////////////////////////////////////////////////////



    ////////////////////////////////////////////////////////////////
    // PUBLIC CONSTRUCTORS
    ////////////////////////////////////////////////////////////////

    public AbstractProcessingDrawer()
    {
        
    }



    ////////////////////////////////////////////////////////////////
    // PUBLIC METHODS
    ////////////////////////////////////////////////////////////////
    
    public void scale( double x , double y , double z )
    {
        scale( (float)x , (float)y , (float)z );
    }
    
    
    public void translate( double x , double y , double z )
    {
        translate( (float)x , (float)y , (float)z );
    }
    
    
    public void rotate( double angle , double x , double y , double z )
    {
        rotate( (float)angle , (float)x , (float)y , (float)z );
    }
    
    
    public void vertex( double x , double y )
    {
        vertex( (float)x , (float)y );
    }
    
    
    public void vertex( double x , double y , double z )
    {
        vertex( (float)x , (float)y , (float)z );
    }
    
    
    public void line( double x1 , double y1 , double x2 , double y2 )
    {
        line( (float)x1 , (float)y1 , (float)x2 , (float)y2 );
    }
    
    
    public void line( double x1 , double y1 , double z1 , double x2 , double y2 , double z2 )
    {
        line( (float)x1 , (float)y1 , (float)z1 , (float)x2 , (float)y2 , (float)z2 );
    }
    
    
    public int color( double v1 , double v2 , double v3 )
    {
        return color( (float)v1 , (float)v2 , (float)v3 );
    }
    
    
    public int color( double v1 , double v2 , double v3 , double alpha )
    {
        return color( (float)v1 , (float)v2 , (float)v3 , (float)alpha );
    }
    
    
    public PShape cylinder( double height , double radius , int color )
    {
        PShape top = createShape();
        PShape bottom = createShape();
        PShape wall = createShape();
        top.beginShape();
        bottom.beginShape();
        wall.beginShape( this.TRIANGLE_STRIP );
        for( double angle=0.0; angle<=2.0*Math.PI; angle+=2.0*Math.PI/10.0 ) {
            double x = radius * Math.cos( angle );
            double y = radius * Math.sin( angle );
            top.vertex( (float)x , (float)y , (float)height );
            bottom.vertex( (float)x , (float)y , 0.0f );
            wall.vertex( (float)x , (float)y , 0.0f );
            wall.vertex( (float)x , (float)y , (float)height );
        }
        top.endShape( this.CLOSE );
        bottom.endShape( this.CLOSE );
        wall.endShape( this.CLOSE );
        PShape cylinder = createShape( this.GROUP );
        cylinder.addChild( top );
        cylinder.addChild( bottom );
        cylinder.addChild( wall );
        return cylinder;
    }
    
    
    public PShape cone( double height , double radius , int color )
    {
        PShape bottom = createShape();
        PShape wall = createShape();
        bottom.beginShape();
        wall.beginShape( this.TRIANGLE_STRIP );
        for( double angle=0.0; angle<=2.0*Math.PI; angle+=2.0*Math.PI/10.0 ) {
            double x = radius * Math.cos( angle );
            double y = radius * Math.sin( angle );
            bottom.vertex( (float)x , (float)y , 0.0f );
            wall.vertex( (float)x , (float)y , 0.0f );
            wall.vertex( 0.0f , 0.0f , (float)height );
        }
        bottom.endShape( this.CLOSE );
        wall.endShape( this.CLOSE );
        PShape cylinder = createShape( this.GROUP );
        cylinder.addChild( bottom );
        cylinder.addChild( wall );
        return cylinder;
    }
    
    
    public PShape arrow( double height , double radius , int color )
    {
        PShape arrow = createShape( this.GROUP );
        arrow.addChild( this.cylinder( height * 0.8 , radius , color ) );
        PShape cone = this.cone( height * 0.2 , radius * 2.0 , color );
        cone.translate( 0.0f , 0.0f , (float)(height * 0.8) );
        arrow.addChild( cone );
        return arrow;
    }
    
    
    
    ////////////////////////////////////////////////////////////////
    // PROTECTED METHODS
    ////////////////////////////////////////////////////////////////
    
    protected PShape generateReferenceFramePShape( float theLength , int theColor )
    {
        final float theWidth = 0.1f * theLength;
        final float boxSide = 0.12f * theLength;
        // we create the axes independently
        stroke( 0 );
        PShape box = createShape( BOX , boxSide , boxSide , boxSide );
        box.setStrokeWeight( this.theStroke( theLength ) );
        box.translate( boxSide / 2 , boxSide / 2 , boxSide / 2 );
        box.setFill( theColor );
        PShape xAxisShape = generateAxisXPShape( theLength , theWidth , boxSide , theColor );
        xAxisShape.rotateY( HALF_PI );
        PShape yAxisShape = generateAxisYPShape( theLength , theWidth , boxSide , theColor );
        yAxisShape.rotateZ( -HALF_PI );
        yAxisShape.rotateX( -HALF_PI );
        PShape zAxisShape = generateAxisZPshape( theLength , theWidth , boxSide , theColor );
        // we merge the axes to form the reference frame
        PShape rf = createShape( GROUP );
        rf.addChild( xAxisShape );
        rf.addChild( yAxisShape );
        rf.addChild( zAxisShape );
        rf.addChild( box );
        //rf.setFill( theColor );
        return rf;
    }

    
    
    ////////////////////////////////////////////////////////////////
    // PRIVATE METHODS
    ////////////////////////////////////////////////////////////////
    
    private float theStroke( float theWidth )
    {
        return 1.0e0f;
    }


    private PShape generateAxisXPShape( float theLength , float theWidth , float boxSide , int theColor )
    {
        // x axis is an extruded square
        PShape top = createShape();
        PShape wall = createShape();
        top.beginShape();
        top.strokeWeight( this.theStroke( theLength ) );
        wall.beginShape( QUAD_STRIP );
        wall.strokeWeight( this.theStroke( theLength ) );
        top.stroke( 0 );
        wall.stroke( 0 );
        // 1
        top.vertex( 0.0f , 0.0f , theLength );
        wall.vertex( 0.0f , 0.0f , theLength );
        wall.vertex( 0.0f , 0.0f , boxSide );
        // 2
        top.vertex( -theWidth , 0.0f , theLength );
        wall.vertex( -theWidth , 0.0f , theLength );
        wall.vertex( -theWidth , 0.0f , boxSide );
        // 3
        top.vertex( -theWidth , theWidth , theLength );
        wall.vertex( -theWidth , theWidth , theLength );
        wall.vertex( -theWidth , theWidth , boxSide );
        // 4
        top.vertex( 0.0f , theWidth , theLength );
        wall.vertex( 0.0f , theWidth , theLength );
        wall.vertex( 0.0f , theWidth , boxSide );
        // 1
        wall.vertex( 0.0f , 0.0f , theLength );
        wall.vertex( 0.0f , 0.0f , boxSide );
        wall.endShape();
        top.endShape( CLOSE );
        top.setFill( this.color( 255 , 0 , 0 ) );
        wall.setFill( theColor );
        // we merge both shapes
        PShape bar = createShape( GROUP );
        bar.addChild( top );
        bar.addChild( wall );
        return bar;
    }


    private PShape generateAxisY0PShape( float theLength , float theWidth , float boxSide , int theColor )
    {
        // y axis is an extruded triangle
        PShape top = createShape();
        PShape wall = createShape();
        top.beginShape();
        top.strokeWeight( this.theStroke( theLength ) );
        wall.beginShape( QUAD_STRIP );
        wall.strokeWeight( this.theStroke( theLength ) );
        top.stroke( 0 );
        wall.stroke( 0 );
        // 1
        top.vertex( 0.0f , 0.0f , theLength );
        wall.vertex( 0.0f , 0.0f , theLength );
        wall.vertex( 0.0f , 0.0f , boxSide );
        // 2
        top.vertex( theWidth , 0.0f , theLength );
        wall.vertex( theWidth , 0.0f , theLength );
        wall.vertex( theWidth , 0.0f , boxSide );
        // 3
        top.vertex( 0.0f , -theWidth , theLength );
        wall.vertex( 0.0f , -theWidth , theLength );
        wall.vertex( 0.0f , -theWidth , boxSide );
        // 1
        wall.vertex( 0.0f , 0.0f , theLength );
        wall.vertex( 0.0f , 0.0f , boxSide );
        wall.endShape();
        top.endShape( CLOSE );
        top.setFill( this.color( 0 , 255 , 0 ) );
        wall.setFill( theColor );
        // we merge both shapes
        PShape bar = createShape( GROUP );
        bar.addChild( top );
        bar.addChild( wall );
        return bar;
    }


    private PShape generateAxisY1PShape( float theLength , float theWidth , float boxSide , int theColor )
    {
        // y axis is an extruded triangle
        PShape top = createShape();
        PShape wall = createShape();
        top.beginShape();
        top.strokeWeight( this.theStroke( theLength ) );
        wall.beginShape( QUAD_STRIP );
        wall.strokeWeight( this.theStroke( theLength ) );
        top.stroke( 0 );
        wall.stroke( 0 );
        // 1
        float x = 0.0f;
        float y = 0.0f;
        top.vertex( x , y , theLength );
        wall.vertex( x , y , theLength );
        wall.vertex( x , y , boxSide );
        // 2
        x = theWidth * (float)Math.cos( 15.0 * PI / 180.0 );
        y = theWidth * (float)Math.sin( 15.0 * PI / 180.0 );
        top.vertex( x , y , theLength );
        wall.vertex( x , y , theLength );
        wall.vertex( x , y , boxSide );
        // 3
        x = theWidth * (float)Math.cos( 75.0 * PI / 180.0 );
        y = theWidth * (float)Math.sin( 75.0 * PI / 180.0 );
        top.vertex( x , y , theLength );
        wall.vertex( x , y , theLength );
        wall.vertex( x , y , boxSide );
        // 1
        wall.vertex( 0.0f , 0.0f , theLength );
        wall.vertex( 0.0f , 0.0f , boxSide );
        wall.endShape();
        top.endShape( CLOSE );
        top.setFill( this.color( 0 , 255 , 0 ) );
        wall.setFill( theColor );
        // we merge both shapes
        PShape bar = createShape( GROUP );
        bar.addChild( top );
        bar.addChild( wall );
        return bar;
    }


    private PShape generateAxisYPShape( float theLength , float theWidth , float boxSide , int theColor )
    {
        // y axis is an extruded triangle
        PShape top = createShape();
        PShape wall = createShape();
        top.beginShape();
        top.strokeWeight( this.theStroke( theLength ) );
        wall.beginShape( QUAD_STRIP );
        wall.strokeWeight( this.theStroke( theLength ) );
        top.stroke( 0 );
        wall.stroke( 0 );
        // 1
        float x = 0.0f;
        float y = 0.0f;
        top.vertex( x , y , theLength );
        wall.vertex( x , y , theLength );
        wall.vertex( x , y , boxSide );
        // 2
        x = theWidth;
        y = theWidth * (float)Math.sin( 15.0 * PI / 180.0 );
        top.vertex( x , y , theLength );
        wall.vertex( x , y , theLength );
        wall.vertex( x , y , boxSide );
        // 3
        x = theWidth * (float)Math.sin( 15.0 * PI / 180.0 );
        y = theWidth;
        top.vertex( x , y , theLength );
        wall.vertex( x , y , theLength );
        wall.vertex( x , y , boxSide );
        // 1
        wall.vertex( 0.0f , 0.0f , theLength );
        wall.vertex( 0.0f , 0.0f , boxSide );
        wall.endShape();
        top.endShape( CLOSE );
        top.setFill( this.color( 0 , 255 , 0 ) );
        wall.setFill( theColor );
        // we merge both shapes
        PShape bar = createShape( GROUP );
        bar.addChild( top );
        bar.addChild( wall );
        return bar;
    }


    private PShape generateAxisZ0Pshape( float theLength , float theWidth , float boxSide , int theColor )
    {
        // z is an extruded quarter circle
        PShape top = createShape();
        PShape wall = createShape();
        top.beginShape();
        top.strokeWeight( this.theStroke( theLength ) );
        wall.beginShape( QUAD_STRIP );
        wall.strokeWeight( this.theStroke( theLength ) );
        top.stroke( 0 );
        wall.stroke( 0 );
        // 1
        top.vertex( 0.0f , 0.0f , theLength );
        wall.vertex( 0.0f , 0.0f , theLength );
        wall.vertex( 0.0f , 0.0f , boxSide );
        // 2
        top.vertex( theWidth , 0.0f , theLength );
        wall.vertex( theWidth , 0.0f , theLength );
        wall.vertex( theWidth , 0.0f , boxSide );
        wall.noStroke();
        int Npoints = 5;
        for( int n = 1; n < Npoints; n++ ) {
            float theta = ( HALF_PI * n ) / Npoints;
            float x = (float)( theWidth * Math.cos( theta ) );
            float y = (float)( theWidth * Math.sin( theta ) );
            top.vertex( x , y , theLength );
            wall.vertex( x , y , theLength );
            wall.vertex( x , y , boxSide );
        }
        // 3
        wall.stroke( 0 );
        top.vertex( 0.0f , theWidth , theLength );
        wall.vertex( 0.0f , theWidth , theLength );
        wall.vertex( 0.0f , theWidth , boxSide );
        wall.endShape();
        top.endShape( CLOSE );
        top.setFill( this.color( 0 , 0 , 255 ) );
        wall.setFill( theColor );
        // we merge both shapes
        PShape bar = createShape( GROUP );
        bar.addChild( top );
        bar.addChild( wall );
        return bar;
    }


    private PShape generateAxisZ1Pshape( float theLength , float theWidth , float boxSide , int theColor )
    {
        // z is an extruded quarter circle
        PShape top = createShape();
        PShape wall = createShape();
        top.beginShape();
        top.strokeWeight( this.theStroke( theLength ) );
        wall.beginShape( QUAD_STRIP );
        wall.strokeWeight( this.theStroke( theLength ) );
        top.stroke( 0 );
        wall.stroke( 0 );
        // 1
        top.vertex( 0.0f , 0.0f , theLength );
        wall.vertex( 0.0f , 0.0f , theLength );
        wall.vertex( 0.0f , 0.0f , boxSide );
        // 2
        top.vertex( 0.0f , theWidth , theLength );
        wall.vertex( 0.0f , theWidth , theLength );
        wall.vertex( 0.0f , theWidth , boxSide );
        wall.noStroke();
        int Npoints = 5;
        for( int n = 1; n < Npoints; n++ ) {
            float theta = ( HALF_PI * n ) / Npoints;
            float x = (float)( theWidth - theWidth * Math.cos( theta ) );
            float y = (float)( theWidth - theWidth * Math.sin( theta ) );
            top.vertex( x , y , theLength );
            wall.vertex( x , y , theLength );
            wall.vertex( x , y , boxSide );
        }
        // 3
        wall.stroke( 0 );
        top.vertex( theWidth , 0.0f , theLength );
        wall.vertex( theWidth , 0.0f , theLength );
        wall.vertex( theWidth , 0.0f , boxSide );
        wall.endShape();
        top.endShape( CLOSE );
        top.setFill( this.color( 0 , 0 , 255 ) );
        wall.setFill( theColor );
        // we merge both shapes
        PShape bar = createShape( GROUP );
        bar.addChild( top );
        bar.addChild( wall );
        return bar;
    }


    private PShape generateAxisZ2Pshape( float theLength , float theWidth , float boxSide , int theColor )
    {
        // z is an extruded quarter circle
        PShape top = createShape();
        PShape wall = createShape();
        top.beginShape();
        top.strokeWeight( this.theStroke( theLength ) );
        wall.beginShape( QUAD_STRIP );
        wall.strokeWeight( this.theStroke( theLength ) );
        top.stroke( 0 );
        wall.stroke( 0 );
        // 1
        top.vertex( 0.0f , 0.0f , theLength );
        wall.vertex( 0.0f , 0.0f , theLength );
        wall.vertex( 0.0f , 0.0f , boxSide );
        // 2
        top.vertex( 0.0f , theWidth , theLength );
        wall.vertex( 0.0f , theWidth , theLength );
        wall.vertex( 0.0f , theWidth , boxSide );
        // 3
        top.vertex( theWidth / 6 , theWidth / 6 , theLength );
        wall.vertex( theWidth / 6 , theWidth / 6 , theLength );
        wall.vertex( theWidth / 6 , theWidth / 6 , boxSide );
        // 4
        top.vertex( theWidth , 0.0f , theLength );
        wall.vertex( theWidth , 0.0f , theLength );
        wall.vertex( theWidth , 0.0f , boxSide );
        // 1
        top.vertex( 0.0f , 0.0f , theLength );
        wall.vertex( 0.0f , 0.0f , theLength );
        wall.vertex( 0.0f , 0.0f , boxSide );
        wall.endShape();
        top.endShape( CLOSE );
        top.setFill( this.color( 0 , 0 , 255 ) );
        wall.setFill( theColor );
        // we merge both shapes
        PShape bar = createShape( GROUP );
        bar.addChild( top );
        bar.addChild( wall );
        return bar;
    }


    private PShape generateAxisZPshape( float theLength , float theWidth , float boxSide , int theColor )
    {
        // z is an extruded quarter circle
        PShape top = createShape();
        PShape wall = createShape();
        PShape bottom = createShape();
        top.beginShape();
        top.strokeWeight( this.theStroke( theLength ) );
        wall.beginShape( QUAD_STRIP );
        wall.strokeWeight( this.theStroke( theLength ) );
        bottom.beginShape();
        bottom.noFill();
        bottom.strokeWeight( this.theStroke( theLength ) );
        top.stroke( 0 );
        wall.stroke( 0 );
        bottom.stroke( 0 );
        // 1
        top.vertex( 0.0f , 0.0f , theLength );
        wall.vertex( 0.0f , 0.0f , theLength );
        wall.vertex( 0.0f , 0.0f , boxSide );
        bottom.vertex( 0.0f , 0.0f , boxSide );
        wall.noStroke();
        int Npoints = 5;
        for( int n = 1; n < Npoints; n++ ) {
            float theta = PI + HALF_PI + ( HALF_PI * n ) / Npoints;
            float x = (float)( theWidth * Math.cos( theta ) );
            float y = (float)( theWidth + theWidth * Math.sin( theta ) );
            top.vertex( x , y , theLength );
            wall.vertex( x , y , theLength );
            wall.vertex( x , y , boxSide );
            bottom.vertex( x , y , boxSide );
        }
        // 2
        wall.stroke( 0 );
        top.vertex( theWidth , theWidth , theLength );
        wall.vertex( theWidth , theWidth , theLength );
        wall.vertex( theWidth , theWidth , boxSide );
        bottom.vertex( theWidth , theWidth , boxSide );
        wall.noStroke();
        for( int n = 1; n < Npoints; n++ ) {
            float theta = HALF_PI + ( HALF_PI * n ) / Npoints;
            float x = (float)( theWidth + theWidth * Math.cos( theta ) );
            float y = (float)( theWidth * Math.sin( theta ) );
            top.vertex( x , y , theLength );
            wall.vertex( x , y , theLength );
            wall.vertex( x , y , boxSide );
            bottom.vertex( x , y , boxSide );
        }
        // 1
        wall.stroke( 0 );
        top.vertex( 0.0f , 0.0f , theLength );
        wall.vertex( 0.0f , 0.0f , theLength );
        wall.vertex( 0.0f , 0.0f , boxSide );
        bottom.vertex( 0.0f , 0.0f , boxSide );
        top.endShape( CLOSE );
        wall.endShape();
        bottom.endShape( CLOSE );
        top.setFill( this.color( 0 , 0 , 255 ) );
        wall.setFill( theColor );
        // we merge both shapes
        PShape bar = createShape( GROUP );
        bar.addChild( top );
        bar.addChild( wall );
        bar.addChild( bottom );
        return bar;
    }


    





/*
public class GnssDrawer
    implements Drawable
{
    ////////////////////////////////////////////////////////////////
    // PRIVATE VARIABLES
    ////////////////////////////////////////////////////////////////
    private NoisyGnssReceiver gnss;
    private PShape gnssShape;
    
    
    
    ////////////////////////////////////////////////////////////////
    // PUBLIC CONSTRUCTORS
    ////////////////////////////////////////////////////////////////
    
    public GnssDrawer( NoisyGnssReceiver theGnss , int theLength , int theColor )
    {
        this.gnss = theGnss;
        this.gnssShape = this.generateGnssPShape( theLength , theColor );
    }
    
    
    
    ////////////////////////////////////////////////////////////////
    // PUBLIC METHODS
    ////////////////////////////////////////////////////////////////
    
    
    public void draw()
    {
        
        
    }
    
    
    
    ////////////////////////////////////////////////////////////////
    // PRIVATE METHODS
    ////////////////////////////////////////////////////////////////
    
    private PShape generateGnssPShape( float theWidth , int theColor )
    {
        float boxSide = 0.12f * theWidth;
        // we create the axes independently
        stroke(0);
        PShape box = createShape( BOX , boxSide ,  boxSide , boxSide );
        box.setStrokeWeight( theWidth/10.0f );
        box.translate( boxSide/2 , boxSide/2 , boxSide/2 );
        box.setFill( theColor );
        return box;
    }
    

}




public class GUI
{
    
}
*/

}
