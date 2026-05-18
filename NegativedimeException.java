class NegativedimeException extends Exception{
    public void StringToString(){
        return "dimension cannot be negative";
    }
}
  int Area(int a,int b) throws NegativedimeException{
    if(a<0 || b<0){
        throw new NegativedimeException();
        int area=a*b;
        return area;
    }
  }