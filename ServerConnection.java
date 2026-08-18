public class ServerConnection {
  String IPAddress;

  ServerConnection(String IPAddress) {
    this.IPAddress = IPAddress;
    System.out.println("Connection opened to" + IPAddress);

  }

  public static void main(String[] args) {

    {
      ServerConnection Sc = new ServerConnection("192.168.1.10");

    }
    System.gc();
    System.out.println("Garabage collection requested");

  }

}
