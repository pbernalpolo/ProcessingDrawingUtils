package processingDrawingUtils;


import numericalLibrary.types.Vector3;
import processing.core.PShape;



/**
 * Implements a drawer for points: elements that have a position but no orientation.
 * <p>
 * Meant for sensors whose measurement only depends on their position, like barometers or GNSS receivers.
 * Drawing them with {@link FrameWithPoseDrawer} would suggest an orientation that is meaningless for them.
 * <p>
 * The point is drawn as four thin pyramids whose apexes meet at the point,
 * and whose bases are at the vertices of a regular tetrahedron centered at the point.
 * The bases are triangles, each one with a side facing each of the other three pyramids, so the lines that bisect a base point to the other pyramids.
 * The faces have black borders, as the shapes of {@link MovingFrameDrawer}, so that they can be told apart.
 * The shape is built once, so drawing it is cheap.
 * It is aligned with the axes of the reference frame, so it rotates with it.
 */
public class PointDrawer
    implements DrawableComponent
{
    ////////////////////////////////////////////////////////////////
    /// PRIVATE CONSTANTS
    ////////////////////////////////////////////////////////////////

    /**
     * Radius of the base of the pyramids relative to their height.
     */
    private static final float BASE_RADIUS = 0.15f;

    /**
     * Weight of the borders of the faces.
     */
    private static final float STROKE_WEIGHT = 1.0f;

    /**
     * Unit vectors pointing to the vertices of a regular tetrahedron centered at the origin.
     */
    private static final float[][] TETRAHEDRON_VERTICES = {
            {  1 ,  1 ,  1 },
            {  1 , -1 , -1 },
            { -1 ,  1 , -1 },
            { -1 , -1 ,  1 } };



    ////////////////////////////////////////////////////////////////
    /// PRIVATE VARIABLES
    ////////////////////////////////////////////////////////////////

    /**
     * Position of the point relative to the reference frame.
     */
    private Vector3 pointPosition;

    /**
     * {@link PShape} that represents the point.
     */
    private PShape shape;



    ////////////////////////////////////////////////////////////////
    /// PUBLIC CONSTRUCTORS
    ////////////////////////////////////////////////////////////////

    /**
     * Constructs a {@link PointDrawer}.
     *
     * @param processingDrawer  {@link AbstractProcessingDrawer} used to build the shape.
     * @param positionOfPoint   {@link Vector3} that describes the position of the point. The reference is kept, so changes in it are reflected in the drawing.
     * @param size  height of the pyramids, i.e., distance from the point to the bases.
     * @param color color of the pyramids.
     */
    public PointDrawer( AbstractProcessingDrawer processingDrawer , Vector3 positionOfPoint , float size , int color )
    {
        this.pointPosition = positionOfPoint;
        this.shape = generateShape( processingDrawer , size , color );
    }



    ////////////////////////////////////////////////////////////////
    /// PUBLIC METHODS
    ////////////////////////////////////////////////////////////////

    /**
     * Sets the position of the point relative to its reference frame.
     * <p>
     * Updates the internal reference, so changes in the input {@link Vector3} will be reflected in the drawing.
     *
     * @param positionRelativeToReferenceFrame  {@link Vector3} that describes the position of the point relative to its reference frame.
     */
    public void setPositionRelativeToReferenceFrame( Vector3 positionRelativeToReferenceFrame )
    {
        this.pointPosition = positionRelativeToReferenceFrame;
    }


    /**
     * {@inheritDoc}
     */
    public void draw( AbstractProcessingDrawer pd )
    {
        pd.pushMatrix();
        pd.translate( this.pointPosition.x() , this.pointPosition.y() , this.pointPosition.z() );
        pd.shape( this.shape );
        pd.popMatrix();
    }



    ////////////////////////////////////////////////////////////////
    /// PRIVATE STATIC METHODS
    ////////////////////////////////////////////////////////////////

    /**
     * Builds the four pyramids.
     * <p>
     * The base is a triangle, so every edge of the triangles is an edge of the pyramid, and the stroke only draws the borders of the faces.
     * <p>
     * Each pyramid has its apex at the origin and a triangular base centered at  size u ,
     * where  u  is the unit vector pointing to a vertex of the tetrahedron.
     * The base is spanned by two unit vectors  e1, e2  orthogonal to  u .
     * e1  is the projection of the direction to another vertex onto the plane of the base.
     * The projections of the other three vertices are 120 degrees apart, so the base vertices are placed at 60, 180 and 300 degrees from  e1 :
     * then the midpoint of each side points to one of the other vertices, and so does the bisector through the opposite base vertex.
     */
    private static PShape generateShape( AbstractProcessingDrawer pd , float size , int color )
    {
        PShape shape = pd.createShape();
        shape.beginShape( AbstractProcessingDrawer.TRIANGLES );
        shape.stroke( 0 );
        shape.strokeWeight( STROKE_WEIGHT );
        shape.fill( color );
        float baseRadius = BASE_RADIUS * size;
        for( int n=0; n<TETRAHEDRON_VERTICES.length; n++ ) {
            Vector3 u = Vector3.fromComponents( TETRAHEDRON_VERTICES[n][0] , TETRAHEDRON_VERTICES[n][1] , TETRAHEDRON_VERTICES[n][2] ).normalizeInplace();
            // e1: direction to the next vertex projected onto the plane orthogonal to u; e2 = u x e1.
            float[] next = TETRAHEDRON_VERTICES[(n+1)%TETRAHEDRON_VERTICES.length];
            Vector3 uNext = Vector3.fromComponents( next[0] , next[1] , next[2] );
            Vector3 e1 = uNext.subtract( u.scale( uNext.dot( u ) ) ).normalizeInplace();
            Vector3 e2 = u.crossProduct( e1 );
            // Base vertices at 60, 180 and 300 degrees from e1, so that the side between the first and the last faces e1.
            Vector3[] b = new Vector3[3];
            for( int i=0; i<3; i++ ) {
                double angle = 2.0 * Math.PI * i / 3.0;
                b[i] = u.scale( size )
                        .addInplace( e1.scale( baseRadius * Math.cos( angle ) ) )
                        .addInplace( e2.scale( baseRadius * Math.sin( angle ) ) );
            }
            // Sides: apex at the origin.
            for( int i=0; i<3; i++ ) {
                shape.vertex( 0 , 0 , 0 );
                vertex( shape , b[i] );
                vertex( shape , b[(i+1)%3] );
            }
            // Base.
            vertex( shape , b[0] );
            vertex( shape , b[1] );
            vertex( shape , b[2] );
        }
        shape.endShape();
        return shape;
    }


    private static void vertex( PShape shape , Vector3 v )
    {
        shape.vertex( (float)v.x() , (float)v.y() , (float)v.z() );
    }

}
