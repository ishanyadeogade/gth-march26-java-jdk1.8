

interface Square{
    int getSquare(int no) throws Exception;
}
public class App006{
    public static void main(String[] args) throws Exception {
		
		/*
		Square sq = (no)->no*no;
		IO.println(sq.getSquare(3));
		*/
		
		IO.println(	( (Square)( (no)->no*no ) ).getSquare(3) );
    }
}

/*
9
*/