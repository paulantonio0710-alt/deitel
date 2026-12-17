public class Clock{
  private int minute;
  private int hour;
  private int seconds;
  
  public Clock(int hour, int minute, int seconds){
    if(hour < 24 && hour > 0){
      this.hour = hour;
    }else{
      this.hour = 0;
    }
    if(minute < 60 && minute > 0){
      this.minute = minute;
    }else{
      this.minute = 0;
    }
    if(seconds < 60 && seconds > 0){
      this.seconds = seconds;
    }else{
      this.seconds = 0;
    }
  }
  public void setHour(int hour){
    if(hour < 24 && hour > 0){
      this.hour = hour;
    }else{
      this.hour = 0;
    }
  }
  public int getHour(){
    return hour;
  }
  public void setMinute(int minute){
    if(minute < 60 && minute > 0){
      this.minute = minute;
    }else{
      this.minute = 0;
    }
  }
  public int getMinute(){
    return minute;
  }
  public void setSeconds(int seconds){
    if(seconds < 60 && seconds > 0){
      this.seconds = seconds;
    }else{
      this.seconds = 0;
    }
  }
  public int getSeconds(){
    return seconds;
  }
  public String toString(){
    return "The time is " + hour +":" + minute + ":" + seconds;
  }
}
