public class Protocol {
    public static void main(String[] args){ 
        String url="http:\\ www.google.com";

        String Protocol=url.substring(0, url.indexOf(":"));

        if(Protocol.equals("http")){
            System.out.println("hyper text transfer protocol");
        }
        else if(Protocol.equals("ftb")){
            System.out.println("file transfer protocol");
        }

        String ext=url.substring(url.lastIndexOf(".")+1);

        if(ext.equals("com")){
            System.out.println("commercial");
        }
        else if(ext.equals("gov")){
            System.out.println("goverment ");
        }
        else if(ext.equals("net")){
            System.out.println("network");
}

}

}
