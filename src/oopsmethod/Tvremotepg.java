package oopsmethod;
class TvRemote{
	public void onoff()
	{
		System.out.println("onoff");
	}
	public void channel()
	{
		System.out.println("channel");
	}
}
//here smart tv remote extends tv remote
 
class Smarttvremote extends TvRemote{
	public void Wifi()
	{
		System.out.println("wifi");
	}
	public void OTTplateform()
	{
		System.out.println("ott");
	}
}
// here tv inheritance smart tv remote

class Tv extends Smarttvremote{
	public void resolution()
	{
		System.out.println("resolution");
	}	
}
public class Tvremotepg {
	public static void main(String[] args) {
		// TODO Auto-generated method stub 
        Tv ob=new Tv();
        ob.resolution();
        ob.Wifi();
        ob.OTTplateform();
        ob.onoff();
        ob.channel();
}
}
