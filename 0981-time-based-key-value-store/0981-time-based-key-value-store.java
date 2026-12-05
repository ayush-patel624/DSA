class TimeMap {

    HashMap<String,ArrayList<ArrayList<Object>>> map;

    public TimeMap() {
        map=new HashMap<>();
    }

    public void set(String key,String value,int timestamp) {
        map.putIfAbsent(key,new ArrayList<>());

        ArrayList<Object> temp=new ArrayList<>();
        temp.add(value);
        temp.add(timestamp);

        map.get(key).add(temp);
    }

    public String get(String key,int timestamp) {
        if(!map.containsKey(key)) return "";

        ArrayList<ArrayList<Object>> values=map.get(key);

        int low=0;
        int high=values.size()-1;
        int res=-1;

        while(low<=high){
            int mid=low+(high-low)/2;
            int time=(int)values.get(mid).get(1);

            if(time<=timestamp){
                res=mid;
                low=mid+1;
            }else{
                high=mid-1;
            }
        }

        return res==-1 ? "" : (String)values.get(res).get(0);
    }
}