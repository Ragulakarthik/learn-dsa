class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb=new StringBuilder();
        for(String s:strs){
            sb.append(s.length());
            sb.append("#");
            sb.append(s);
        }
        System.out.println(sb.toString());
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> li= new ArrayList<>();
        int i=0;
        int j=0;
        while(j<str.length()){
            if(str.charAt(j)=='#'){
                int len=Integer.parseInt(str.substring(i,j));
                String s=str.substring(j+1,j+len+1);                              
                li.add(s);
                i=j+len+1;
                j=j+len+1;
            }
            else{
                j++;
            }
        }
        return li;
    }
}
