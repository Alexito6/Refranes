import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        Set<String> refranes=getRefranesSinDuplicados();
        System.out.println("Refranes duplicados eliminados: "+ (getRefranes().size()-refranes.size()));

        String cadena=preguntarPalabra(scanner);
        Set<String> setRefranes= getRefranesUser(cadena,refranes);

        if (setRefranes.isEmpty()){
            System.out.println("No hay ningun refrán con esa palabra :(");
        }
        else {
            for (String refran:setRefranes){
                System.out.println(refran);
            }
        }

    }
    private static String preguntarPalabra(Scanner scanner) {
        System.out.println("Dame una palabra y te diré que refranes contienen esa palabra");
        String cadena;
        return cadena=scanner.nextLine();
    }
    private static Set<String> getRefranesUser(String cadena,Set<String> refranes){
        Set<String> refranesUser=new HashSet<>();
        for (String refran:refranes){
            if (refran.contains(cadena)){
                refranesUser.add(refran);
            }
        }
        return refranesUser;
    }
    private static List<String> getRefranes(){
        List<String> listaRefranes=new ArrayList<>();
        try (BufferedReader br=new BufferedReader(new FileReader("refranes.txt"))){
            String linea;
            while ((linea=br.readLine())!=null){
                listaRefranes.add(linea);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return listaRefranes;
    }

    private static Set<String> getRefranesSinDuplicados(){
        Set<String> setRefranes;
        return setRefranes=new HashSet<>(getRefranes());
    }
    private static void crearDirectorio(Set<String> refranes,String palabra){
        LocalDate diaActual=LocalDate.now();
        if (palabra.charAt(0)>90){
            char letraIniacial= (char) (palabra.charAt(0)-32);
            palabra=letraIniacial+palabra.substring(1);
        }

        File directorio = new File(palabra+".txt");
        if (!directorio.exists()) {
            if (!directorio.mkdirs()) {
                System.err.println("No se pudo crear el directorio. Verifica permisos.");
            }
        }
    }
}

