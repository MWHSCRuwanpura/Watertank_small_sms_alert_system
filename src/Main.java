import java.util.Random;

class Alarm{
    String alarmId;

    Alarm(String alarmId){

        this.alarmId = alarmId;
    }
    public void triggerAlarm(int waterLevel){
        System.out.println("Alarm " + alarmId +" : " +(waterLevel>50?"ON":"OFF"));
    }
}

class Display {

    public void showWaterLevel(int waterLevel) {

        System.out.println("Current Water Level: " + waterLevel + "%");
    }
}

class SMSManager{
    public void sendSMS(int waterLevel){

        System.out.println("SMS Alert: Water level is at " + waterLevel + "%");
    }
}
class ControlPanel {
    private Alarm alarm;

    private Display display;

    private SMSManager smsManager;

    private int waterLevel;

    public void putAlarm(Alarm alarm) {
        this.alarm = alarm;

    }
    public void putDisplay(Display display) {

        this.display = display;
    }
    public void putSMSManager(SMSManager smsManager) {

        this.smsManager = smsManager;
    }
    public void notifyObjects(){
        alarm.triggerAlarm(waterLevel);
        display.showWaterLevel(waterLevel);
        smsManager.sendSMS(waterLevel);
    }
    public void setWaterLevel(int waterLevel) {
        if(this.waterLevel != waterLevel){
            this.waterLevel = waterLevel;
            notifyObjects();
        }
    }
}
class demo {
    public static void main(String[] args) {
        ControlPanel controlPanel = new ControlPanel();
        controlPanel.putAlarm(new Alarm("alarm 1"));

        controlPanel.putDisplay(new Display());
        controlPanel.putSMSManager(new SMSManager());

        Random rand = new Random();
        while (true) {
            controlPanel.setWaterLevel(rand.nextInt(101));
            try {
                Thread.sleep(2000);
            } catch (Exception e) {
            }
            System.out.println("=================================================");
        }
    }
}