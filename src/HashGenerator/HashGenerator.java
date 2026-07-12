package HashGenerator;

import java.security.*;

public class HashGenerator {
    
    public String generateHash(String message,String algorithm){
        StringBuilder output = new StringBuilder();
        
        try{

            MessageDigest md = MessageDigest.getInstance(algorithm);
            byte[] input = message.getBytes();
            byte[] hash = md.digest(input);
            for (byte b : hash) {
                output.append(String.format("%02x",b & 0xff));
            }
            
        }

        catch(NoSuchAlgorithmException  e){

            System.out.println(e);

        }

        return output.toString();
    }

    public boolean compareHash(String hash1,String hash2){

        return hash1.equals(hash2);
    }

}
