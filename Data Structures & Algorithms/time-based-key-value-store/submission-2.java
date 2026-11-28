class TimeMap {
    public class TimeValue
    {
        String value;
        int time;
        TimeValue(String value,int time)
        {
            this.value=value;
            this.time=time;
        }
    }
    Map<String,ArrayList<TimeValue>> timeMap;
    public TimeMap() {
        timeMap=new HashMap();
    }
    
    public void set(String key, String value, int timestamp) {
        if(!timeMap.containsKey(key))
        {
            timeMap.put(key,new ArrayList<>());
        }
        timeMap.get(key).add(new TimeValue(value,timestamp));       

    }
    
    public String get(String key, int timestamp) {
        if(!timeMap.containsKey(key))
        {
            return "";
        }
        return binarySearch(timeMap.get(key),timestamp);
    }
    public String binarySearch(ArrayList<TimeValue> timeArray,int timestamp)
    {
        int low=0,high=timeArray.size()-1;
        String ans="";
        while(low<=high)
        {
            int mid=low+(high-low)/2;
            if(timeArray.get(mid).time==timestamp)
            {
                return timeArray.get(mid).value;
            }
            else if(timeArray.get(mid).time<timestamp)
            {
                ans=timeArray.get(mid).value;
                low=mid+1;
            }
            else
               high=mid-1;
        }
        return ans;
    }
}
