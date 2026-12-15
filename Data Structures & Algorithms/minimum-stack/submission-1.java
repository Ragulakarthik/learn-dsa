class MinStack {
    List<Integer> li;
    List<Integer> prefixMin;
    int min=Integer.MAX_VALUE;
    public MinStack() {
        li=new ArrayList<>();
        prefixMin=new ArrayList<>();
    }
    
    public void push(int val) {
        if(prefixMin.size()==0){
            prefixMin.add(val);
            min=val;
        }
        else{
            min=Math.min(val,min);
            prefixMin.add(min);
        }
        li.add(val);
    }
    
    public void pop() {
        li.remove(li.size()-1);
        prefixMin.remove(prefixMin.size()-1);
        if(prefixMin.size()>0){
            min=prefixMin.get(prefixMin.size()-1);
        }
        else{
            min=Integer.MAX_VALUE;
        }
    }
    
    public int top() {
        return li.get(li.size()-1);
    }
    
    public int getMin() {
        return min;
    }
}
