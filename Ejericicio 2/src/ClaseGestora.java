import java.util.*;

public class ClaseGestora {

    Map<Integer, Persona> personasMap = new HashMap<>();

        public void alta (Persona p) {
            personasMap.put(p.getDni(), p);
        }

        public void baja (Persona p){
            personasMap.remove(p.getDni());
            }

            public boolean modificar (String nuevoNombre, int dni, int nuevaEdad){
                Persona p = personasMap.get(dni);
                if (p == null){
                    return false;
                }
                p.setNombre(nuevoNombre);
                p.setEdad(nuevaEdad);
                return true;
            }

            public void agregarLista (List<Persona> personas){
            for (Persona p : personas){
                personasMap.put(p.getDni(), p);
            }
            }
            public void mostrarMapa(){
            for (Persona p : personasMap.values()){
                System.out.println(p);
            }
            }
        public List <Persona> ordenarPorEdad (){
            List <Persona> lista = new ArrayList<>(personasMap.values());
            lista.sort(Comparator.comparingInt(Persona :: getEdad));
            return lista;
        }

}
