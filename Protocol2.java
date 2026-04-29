public class Protocol2 {
    public static void main(String[] args) {
        String url = "http://www.google.com";


        String protocol=url.substring(0, url.indexOf(":"));

        if(protocol.equals("http")){
            System.out.println("hyper text transfer protocol");
        }
        else if(protocol.equals("ftp")){
            System.out.println("file transfer protocol");
        }

        String ext=url.substring(url.lastIndexOf(".")+1);

        if(ext.equals("com")){
            System.out.println("commmercial");
        }
        else if(ext.equals("gov")){
            System.out.println("goverment");
        }
        else if(ext.equals("org")){
            System.out.println("orgnization");
        }

    }
}
