package utilities;

public class Pair<X,Y>{
    private X first;
    private Y second;
    
    public Pair(final X first, final Y second){
        this.first = first;
        this.second = second;
    }
    
    public X getX(){
        return this.first;
    }
    
    public Y getY(){
        return this.second;
    }
    
    public boolean equals(Object obj) {
        if (this == obj)
                return true;
        if (obj == null)
                return false;
        if (getClass() != obj.getClass())
                return false;
        @SuppressWarnings("rawtypes")
        Pair other = (Pair) obj;
        if (first == null) {
                if (other.first != null)
                        return false;
        } else if (!first.equals(other.first))
                return false;
        if (second == null) {
                if (other.second!= null)
                        return false;
        } else if (!second.equals(other.second))
                return false;
        return true;
    }
    
    @Override
    public int hashCode() {
            final int prime = 31;
            int result = 1;
            result = prime * result + ((this.first == null) ? 0 : this.first.hashCode());
            result = prime * result + ((this.second == null) ? 0 : this.second.hashCode());
            return result;
    }
    
    public String toString(){
        return "("+this.first+","+this.second+")";
    }
}
