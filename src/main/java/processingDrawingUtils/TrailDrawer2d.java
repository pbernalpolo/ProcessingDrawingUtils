package processingDrawingUtils;

import numericalLibrary.types.Vector2;

/**
 * Implements a trails.
 * <p>
 * It can be used to draw the trajectory of a frame.
 */
public class TrailDrawer2d
{
    ////////////////////////////////////////////////////////////////
    // PRIVATE VARIABLES
    ////////////////////////////////////////////////////////////////
    
    /**
     * Array of {@link Vector2} that contains the sequence of positions of the trail.
     * It is used to implement a circular buffer.
     */
    private Vector2[] lr;
    
    /**
     * Number of {@link Vector2}s added to {@link #lr} so far.
     */
    private int N;
    
    /**
     * Current index in the circular buffer.
     * @see #lr
     */
    private int currentIndex;
    
    /**
     * Stroke weight of the trail to be drawn.
     */
    private double sWeight;
    
    /**
     * Color of the trail to be drawn.
     */
    private int color;
    
    
    
    ////////////////////////////////////////////////////////////////
    // PUBLIC CONSTRUCTORS
    ////////////////////////////////////////////////////////////////
    
    /**
     * Constructs a {@link TrailDrawer2d}.
     * 
     * @param capacity  number of elements representing the trail that {@code this} can hold.
     * @param strokeWeight  stroke weight used to draw the trail.
     * @param theColor  color of the trail to be drawn.
     */
    public TrailDrawer2d( int capacity , double strokeWeight , int theColor )
    {
        this.lr = new Vector2[capacity];
        this.sWeight = strokeWeight;
        this.color = theColor;
        this.N = 0;
        this.currentIndex = 0;
    }



    ////////////////////////////////////////////////////////////////
    // PUBLIC METHODS
    ////////////////////////////////////////////////////////////////
    
    /**
     * Adds a {@link Vector2} to the buffer.
     * <p>
     * {@link Vector2}s will be added until the maximum capacity is reached.
     * At that point, the oldest {@link Vector2} will be replaced by the new one.
     * 
     * @param r     {@link Vector2} to add to the trail buffer.
     */
    public void push( Vector2 r )
    {
        if( this.N + 1 < this.lr.length ) {
            this.N++;
        }
        this.currentIndex = this.indexAfter( this.currentIndex );
        this.lr[this.currentIndex] = r;
    }
    
    
    /**
     * {@inheritDoc}
     */
    public void draw( AbstractProcessingDrawer pd )
    {
        pd.strokeWeight( (float)this.sWeight );
        pd.noFill();
        pd.beginShape();
        for( int i = 0, k = this.currentIndex; i < this.N; i++ ) {
            pd.stroke( this.color , ( 1.0f - (float)i / this.N ) * 255 );
            Vector2 r = this.lr[k];
            pd.vertex( r.x() , r.y() );
            k = this.indexBefore( k );
        }
        pd.endShape();
    }
    
    
    
    ////////////////////////////////////////////////////////////////
    // PRIVATE METHODS
    ////////////////////////////////////////////////////////////////
    
    /**
     * Returns the index that comes before the introduced index.
     * <p>
     * It considers the number of {@link Vector3}s introduced so far.
     * 
     * @param index  index of which we want to know its previous.
     * @return  index that comes before the introduced index.
     * 
     * @see #N
     */
    private int indexBefore( int index )
    {
        int possibleIndex = index - 1;
        return ( possibleIndex >= 0 ) ? possibleIndex : this.N - 1;
    }
    
    
    /**
     * Returns the index that goes after the introduced index.
     * <p>
     * It considers the number of {@link Vector3} introduced so far.
     * 
     * @param index     index of which we want to know its posterior.
     * @return  index that goes after the introduced index.
     * 
     * @see #N
     */
    private int indexAfter( int index )
    {
        int possibleIndex = index + 1;
        return ( possibleIndex < this.N ) ? possibleIndex : 0;
    }
    
}
