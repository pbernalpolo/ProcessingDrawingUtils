package processingDrawingUtils;


import numericalLibrary.types.MatrixReal;
import processing.core.PImage;



/**
 * Implements methods required to generate a visual representation of a {@link RealMatrix}.
 * <p>
 * It uses Processing libraries to draw.
 */
public class MatrixDrawer
//    implements DrawableComponent
{
    ////////////////////////////////////////////////////////////////
    // PRIVATE VARIABLES
    ////////////////////////////////////////////////////////////////
    
    /**
     * Utility class used to draw.
     */
    private AbstractProcessingDrawer pd;
    
    /**
     * Border width of each cell of the visual representation of the {@link RealMatrix} in pixels.
     */
    private final int dN = 3;
    
    /**
     * Total width of each cell of the visual representation of the {@link RealMatrix} in pixels.
     */
    private final int N = 10;
    
    
    
    ////////////////////////////////////////////////////////////////
    // PUBLIC CONSTRUCTORS
    ////////////////////////////////////////////////////////////////
    
    /**
     * Constructs the {@link MatrixDrawer}.
     * 
     * @param theProcessingDrawer   {@link AbstractProcessingDrawer} that has access to all Processing functionality.
     */
    public MatrixDrawer( AbstractProcessingDrawer theProcessingDrawer )
    {
        this.pd = theProcessingDrawer;
    }
    
    
    
    ////////////////////////////////////////////////////////////////
    // PUBLIC METHODS
    ////////////////////////////////////////////////////////////////
    
    /**
     * Returns a visual representation of a {@link MatrixReal}.
     * 
     * @param A     {@link MatrixReal} that will be visually represented.
     * @return      {@link PImage} that holds the visual representation of the matrix.
     */
    public PImage pImageFromMatrix( MatrixReal A )
    {
        pd.colorMode( pd.RGB );
        // Set image dimensions.
        int rows = 1+(N+1)*A.rows();
        int cols = 1+(N+1)*A.columns();
        // Get minimum and maximum absolute value of matrix entries.
        MatrixReal Aabs = A.abs();
        double minAabs = Aabs.minEntry();
        double maxAabs = Aabs.maxEntry(); // 1.0e-5;//MAV.get_maxValue();
        double a1 = (Math.exp(1.0)-1.0)/(maxAabs-minAabs);
        double a2 = (Math.exp(255.0)-1.0)/(maxAabs-minAabs);
        double b = 1.0 - a1*minAabs;
        // Draw the matrix into PImage.
        //  Create PImage and draw it white so that we see a grid after drawing the values.
        PImage img = pd.createImage( cols , rows , pd.RGB );
        for(int i=0; i<img.height; i++){
            for(int j=0; j<img.width; j++){
                img.set( j , i , pd.color(255) );
            }
        }
        // Iterate on each entry of the matrix.
        for(int i=0; i<A.rows(); i++) {
            for(int j=0; j<A.columns(); j++) {
                // Choose a color value from 0 to 255 that identifies the magnitude of the value in the matrix.
                //int colV = (int)( 255.0*Math.log( a1*MAV.e[i][j] + b ) );
                //int colV = (int)( Math.log( a2*MAV.e[i][j] + b ) );
                int colorValue = (int)(255.0*(Aabs.entry(i,j)/maxAabs));
                //println( MAV.e[i][j] + " " + Math.log( a2*MAV.e[i][j] + b ) + " " + colV );
                // Choose color in the center of the box and in the border depending on the entry.
                int colorCenter = pd.color( 255 , 0 , 0 );
                int colorBorder = pd.color( colorValue , 0 , 0 );
                double entry = A.entry(i,j);
                if( entry != entry ) {  // is null ?
                    colorCenter = pd.color( 255 );
                    colorBorder = pd.color( 255 );
                } else if( entry < 0.0 ) {  // is negative ?
                    colorCenter = pd.color( 0 , 0 , 255 );
                    colorBorder = pd.color( 0 , 0 , colorValue );
                } else if( entry == 0.0  ||  entry == -0.0  ) {  // is zero ?
                    colorCenter = pd.color( 128 );
                    colorBorder = pd.color( 128 );
                }
                // Set border color.
                for(int ii=0; ii<N; ii++){
                    for(int jj=0; jj<N; jj++){
                        img.set( 1+j*(N+1)+jj , 1+i*(N+1)+ii , colorBorder );
                    }
                }
                // Set center color.
                for(int ii=dN; ii<N-dN; ii++){
                    for(int jj=dN; jj<N-dN; jj++){
                        img.set( 1+j*(N+1)+jj , 1+i*(N+1)+ii , colorCenter );
                    }
                }
            }
        }
        return img;
    }
    
}
