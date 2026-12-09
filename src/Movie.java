    public class Movie extends Product{
        //-director:String
//
        private String director;
        //+Movie()
        public Movie(){

        }
//

        //+Movie(String name, double price ,String
//            director)
        public Movie(String name, double price, String director) {
            super(name, price);
            this.director = director;
        }


//
//+getDirector():String
//

        public String getDirector() {
            return director;
        }

//+setDirector(String director):void
//

        public void setDirector(String director) {
            this.director = director;
        }

//+getDiscount():double

        @Override
        public double getDiscount() {
            return getPrice()-(getPrice()*0.15);
        }
    }


